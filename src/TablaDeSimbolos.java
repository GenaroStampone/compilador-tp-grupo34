import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TablaDeSimbolos {
    private final HashMap<String, RegistroTS> tabla;
    private final HashSet<String> palabrasReservadas;

    public TablaDeSimbolos() {
        this.tabla = new HashMap<>();
        this.palabrasReservadas = new HashSet<>();
        cargarPalabrasReservadas();
    }

    private void cargarPalabrasReservadas() {
        // TP1: palabras reservadas generales (se reconocen sin distinguir mayúsculas/minúsculas)
        palabrasReservadas.add("if");
        palabrasReservadas.add("else");
        palabrasReservadas.add("end_if");
        palabrasReservadas.add("begin");
        palabrasReservadas.add("end");
        palabrasReservadas.add("pout");
        palabrasReservadas.add("ret");
        palabrasReservadas.add("class");
        palabrasReservadas.add("function");
        // Palabras reservadas generales del lenguaje Tp2
        palabrasReservadas.add("pout");
        palabrasReservadas.add("ret");

        // Tipos de datos del Grupo 34 (TP1)
        palabrasReservadas.add("ushortint"); // Tema 2
        palabrasReservadas.add("doublef");   // Tema 8

        // Temas particulares del Grupo 34 (TP2)
        palabrasReservadas.add("while");     // Tema 11
        palabrasReservadas.add("repeat");    // Tema 11
        palabrasReservadas.add("typedef");   // Tema 23
        palabrasReservadas.add("private");   // Tema 27
        palabrasReservadas.add("friend");    // Tema 27
        palabrasReservadas.add("extends");   // Tema 30
    }

    public boolean esPalabraReservada(String lexema) {
        return lexema != null && palabrasReservadas.contains(lexema.toLowerCase(java.util.Locale.ROOT));
    }

    public RegistroTS buscar(String lexema) {
        return tabla.get(lexema);
    }

    //Alta para ID, Cadenas y Tokens sin valor numérico inicial
    public RegistroTS alta(String lexema,int idToken, String tipoToken, int nroLinea) {
        return alta(lexema, idToken, tipoToken, nroLinea, 0.0);
    }

    //Alta para constantes numericas
    public RegistroTS alta(String lexema, int idToken, String tipoToken, int nroLinea, double valorNum) {
        if (!tabla.containsKey(lexema)) {
            RegistroTS registro = new RegistroTS(lexema, idToken, tipoToken, nroLinea, valorNum);
            tabla.put(lexema, registro);
            return registro;
        }
        return tabla.get(lexema);
    }

    // Rango final de DOUBLEF segun TP1: min < |x| < max, admitiendo 0.0.
    // El lexico acepta ademas el limite positivo para que el parser pueda
    // aplicar el signo y volver a validar el valor definitivo (TP2, punto c).
    public boolean verificarRangoDoublef(double val) {
        if (val == 0.0) 
            return true;
        double absVal = Math.abs(val);
        double minVal = 2.2250738585072014e-308;
        double maxVal = 1.7976931348623157e+308;
        return (absVal > minVal && absVal < maxVal);
    }

    public boolean verificarRangoUshortint(double val) {
        return val >= 0.0 && val <= 255.0;
    }

    public boolean verificarRangoUshortint(String lexema) {
        try { // Removemos el sufijo "$us" para obtener solo la parte numérica
            String numeroLimpio = lexema.toLowerCase(java.util.Locale.ROOT).replace("$us", "").trim();
            long val = Long.parseLong(numeroLimpio);
            return val >= 0 && val <= 255;
        }
        catch (NumberFormatException ignored) {
            return false; // Si no es un número válido o excede los límites de parseo
        }
    }

    public RegistroTS registrarConstanteNegativa(String lexemaPositivo, int nroLinea, double valorNum) {
        String lexemaNegativo = "-" + lexemaPositivo;
        RegistroTS regNeg = new RegistroTS(lexemaNegativo, Parser.CTE_DOUBLEF,
                "CTE_DOUBLEF", nroLinea, valorNum);
        tabla.put(lexemaNegativo, regNeg);
        return regNeg;
    }

    // ==========================================
    // METODOS SEMANTICOS TP3
    // ==========================================

    // TEMA 30: Herencia Múltiple con Desambiguado Opción 1.
    // Busca un miembro navegando en el orden de 'clasesHeredadas'.
    public RegistroTS buscarEnHerencia(String nombreClase, String nombreMiembro) {
        return buscarEnHerencia(nombreClase, nombreMiembro, new HashSet<>());
    }

    private RegistroTS buscarEnHerencia(String nombreClase, String nombreMiembro, HashSet<String> visitadas) {
        if (nombreClase == null || !visitadas.add(nombreClase)) {
            return null;
        }
        RegistroTS regClase = buscar(nombreClase);
        if (regClase == null) {
            regClase = buscar(nombreClase + ":main");
        }
        if (regClase == null) {
            return null;
        }
        for (RegistroTS atrib : regClase.getListaAtributos()) {
            if (nombreMiembro.equals(atrib.getNombreSimple())) {
                return atrib;
            }
        }
        for (String clasePadre : regClase.getClasesHeredadas()) {
            RegistroTS hallado = buscarEnHerencia(clasePadre, nombreMiembro, visitadas);
            if (hallado != null) {
                return hallado;
            }
        }
        return null;
    }

    public RegistroTS buscarMetodoEnHerencia(String nombreClase, String nombreMetodo) {
        return buscarMetodoEnHerencia(nombreClase, nombreMetodo, new HashSet<>());
    }

    private RegistroTS buscarMetodoEnHerencia(String nombreClase, String nombreMetodo, HashSet<String> visitadas) {
        if (nombreClase == null || !visitadas.add(nombreClase)) {
            return null;
        }
        RegistroTS metodo = buscar(nombreMetodo + ":main:" + nombreClase);
        if (metodo != null) {
            return metodo;
        }
        RegistroTS regClase = buscar(nombreClase + ":main");
        if (regClase != null) {
            for (String padre : regClase.getClasesHeredadas()) {
                RegistroTS hallado = buscarMetodoEnHerencia(padre, nombreMetodo, visitadas);
                if (hallado != null) {
                    return hallado;
                }
            }
        }
        return null;
    }

    // TEMA 29: Acceso Posicional a Atributos obj[i].
    public RegistroTS obtenerAtributoPosicional(String nombreClase, int indice) {
        RegistroTS regClase = buscar(nombreClase);
        if (regClase == null) {
            return null;
        }
        List<RegistroTS> todosLosAtributos = obtenerTodosLosAtributosHeredados(nombreClase);
        if (indice >= 0 && indice < todosLosAtributos.size()) {
            return todosLosAtributos.get(indice);
        }
        return null;
    }

    public List<RegistroTS> obtenerTodosLosAtributosHeredados(String nombreClase) {
        return obtenerTodosLosAtributosHeredados(nombreClase, new HashSet<>());
    }

    private List<RegistroTS> obtenerTodosLosAtributosHeredados(String nombreClase, HashSet<String> visitadas) {
        List<RegistroTS> lista = new ArrayList<>();
        if (nombreClase == null || !visitadas.add(nombreClase)) {
            return lista;
        }
        RegistroTS regClase = buscar(nombreClase + ":main");
        if (regClase == null) {
            regClase = buscar(nombreClase);
        }
        if (regClase != null) {
            for (String padre : regClase.getClasesHeredadas()) {
                lista.addAll(obtenerTodosLosAtributosHeredados(padre, visitadas));
            }
            lista.addAll(regClase.getListaAtributos());
        }
        return lista;
    }

    public RegistroTS buscarTipoVisible(String nombreTipo, List<String> candidatos) {
        if (nombreTipo == null) {
            return null;
        }
        if (candidatos != null) {
            for (String clave : candidatos) {
                RegistroTS reg = buscar(clave);
                if (reg != null && (reg.esTipoEnum() || "nombre_clase".equalsIgnoreCase(reg.getUso()))) {
                    return reg;
                }
            }
        }
        RegistroTS global = buscar(nombreTipo + ":main");
        if (global != null && (global.esTipoEnum() || "nombre_clase".equalsIgnoreCase(global.getUso()))) {
            return global;
        }
        return null;
    }

    public boolean esHerenciaCircular(String clavePadre, String claveActual) { 
        if (clavePadre == null || claveActual == null) { 
            return false; 
        } 

        // Buscar en la TS asegurando encontrar la clase aunque clavePadre/claveActual no tengan ":main"
        RegistroTS regPadre = buscar(clavePadre.contains(":") ? clavePadre : clavePadre + ":main");
        if (regPadre == null) regPadre = buscar(clavePadre);

        RegistroTS regActual = buscar(claveActual.contains(":") ? claveActual : claveActual + ":main");
        if (regActual == null) regActual = buscar(claveActual);

        if (regPadre == null || regActual == null) {
            return false;
        }

        // Caso 1: Herencia directa o ciclo detectado (compara los lexemas resueltos de la TS, ej. CLASS A EXTENDS A) 
        if (regPadre.getLexema().equalsIgnoreCase(regActual.getLexema())) {
            return true;
        } 

        // Caso 2: Herencia indirecta sobre las clases heredadas del padre (ej. CLASS B EXTENDS A, y luego CLASS A EXTENDS B) 
        for (String claveAncestral : regPadre.getClasesHeredadas()) {
            if (esHerenciaCircular(claveAncestral, regActual.getLexema())) {
                return true; // Se encontró un ciclo en la jerarquía
            }
        } 
        return false; 
    }

    public Map<String, RegistroTS> getTabla() {
        return new HashMap<>(tabla);
    }

    public boolean existeSimbolo(String claveMangled) { 
        return buscar(claveMangled) != null; 
    }
   
    public RegistroTS registrarVariable(String claveMangled, String tipoDato, String uso) { 
        RegistroTS reg = buscar(claveMangled); 
        if (reg == null) { 
            reg = new RegistroTS(claveMangled); 
            tabla.put(claveMangled, reg); 
        } 
        reg.setTipoToken(tipoDato); // ej. "ushortint", "doublef", etc. 
        reg.setUso(uso); // "variable" o "parametro" 
        return reg;
    }

    public RegistroTS registrarClase(String claveMangled, String uso) { 
        RegistroTS reg = buscar(claveMangled); 
        if (reg == null) { 
            reg = new RegistroTS(claveMangled); 
            tabla.put(claveMangled, reg); 
        } 
        reg.setTipoToken("CLASS"); 
        reg.setUso(uso); // "nombre_clase" 
        return reg; 
    }

    public RegistroTS registrarFuncion(String claveMangled, String tipoRetorno, String uso, List<String> tiposParametros) {
        RegistroTS reg = buscar(claveMangled);
        if (reg == null) {
            reg = new RegistroTS(claveMangled);
            tabla.put(claveMangled, reg);
        }
        reg.setTipoToken(tipoRetorno);
        reg.setUso(uso);         // "nombre_funcion" o "metodo"
        if (tiposParametros != null){
            for (String tipo : tiposParametros){
                reg.agregarParametro(tipo);
            }
        }
        return reg;
    }

    public RegistroTS registrarTipoPersonalizado(String claveMangled, String uso, List<RegistroTS> valoresPermitidos) {
        RegistroTS reg = buscar(claveMangled);
        if (reg == null) {
            reg = new RegistroTS(claveMangled);
            tabla.put(claveMangled, reg);
        }
        reg.setTipoToken("typedef");
        reg.setUso(uso);         // "type_name"
        if (valoresPermitidos != null){
            boolean primero = true;
            for (RegistroTS val : valoresPermitidos){
                reg.agregarAtributo(val);
                reg.agregarValorEnum(val.getValorNum());
                if (primero) {
                    reg.setTipoBaseEnum(val.getIdToken() == Parser.CTE_DOUBLEF ? "DOUBLEF" : "USHORTINT");
                    primero = false;
                }
            }
        }
        return reg;
    }

    public boolean tienePermisoAcceso(RegistroTS regClaseDuenia, RegistroTS regMiembro, String ambitoEmisor) {
        if (regMiembro == null || !regMiembro.esPrivado()) {
            return true;
        }
        if (regClaseDuenia == null) {
            return false;
        }
        String nombreClaseDuenia = nombreSimple(regClaseDuenia.getLexema());
        if (contieneSegmento(ambitoEmisor, nombreClaseDuenia)) {
            return true;
        }
        List<String> amigos = regClaseDuenia.getListaAmigos();
        if (amigos != null) {
            for (String amigo : amigos) {
                if (contieneSegmento(ambitoEmisor, nombreSimple(amigo))) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean contieneSegmento(String ambito, String nombre) {
        if (ambito == null || nombre == null || nombre.isEmpty()) {
            return false;
        }
        for (String parte : ambito.split(":")) {
            if (nombre.equals(parte)) {
                return true;
            }
        }
        return false;
    }

    private String nombreSimple(String lexema) {
        if (lexema == null) {
            return "";
        }
        int pos = lexema.indexOf(':');
        return pos >= 0 ? lexema.substring(0, pos) : lexema;
    }

    public boolean esAsignable(RegistroTS reg) { 
        if (reg == null){
            return false;
        }
        String uso = reg.getUso(); 
        return "variable".equalsIgnoreCase(uso) || "parametro".equalsIgnoreCase(uso) || "objeto".equalsIgnoreCase(uso) || "atributo".equalsIgnoreCase(uso); 
    }
    
    public RegistroTS obtenerOCrearConstantePorDefecto(String tipoFuncion) {
        String lexema;
        int idToken;
        String tipoToken;

        if (tipoFuncion != null && ("DOUBLEF".equalsIgnoreCase(tipoFuncion) || "CTE_DOUBLEF".equalsIgnoreCase(tipoFuncion))) {
            lexema = "0.0";
            idToken = Parser.CTE_DOUBLEF;
            tipoToken = "CTE_DOUBLEF";
        } else { // ushortint por defecto
            lexema = "0$us";
            idToken = Parser.CTE_USHORT;
            tipoToken = "CTE_USHORT";
        }

        // alta(...) ya consulta si existe en el HashMap antes de insertar
        RegistroTS reg = alta(lexema, idToken, tipoToken, 0, 0.0);
        reg.setUso("constante");
        return reg;
    }

    // ==========================================
    // INFORMES Y VISUALIZACION
    // ==========================================

    public void imprimirTabla() {
        String lineaSeparadora = "-----------------------------------------------------------------------------------";
        String lineaEncabezado  = "===================================================================================";

        System.out.println("\n" + lineaEncabezado);
        System.out.println("                         CONTENIDO DE LA TABLA DE SÍMBOLOS                         ");
        System.out.println(lineaEncabezado);
        
        System.out.printf("%-30s | %-10s | %-6s | %-6s | %-12s | %-10s | %-10s%n", 
                        "LEXEMA", "TOKEN", "LÍNEA", "LONG", "VALOR", "TIPO", "USO"); 
        System.out.println(lineaSeparadora);

        for (RegistroTS reg : tabla.values()) { 
            boolean tieneUso = (reg.getUso() != null);
            boolean esConstanteOCadena = (reg.getTipoToken() != null &&
                                         (reg.getTipoToken().contains("CTE") || reg.getTipoToken().contains("CADENA")));
            if (tieneUso || esConstanteOCadena) {
                imprimirRegistro(reg);
            } 
        } 
        System.out.println(lineaEncabezado + "\n"); 
    }

    private void imprimirRegistro(RegistroTS reg) {
        // Limpieza de saltos de línea y tabulaciones en el lexema 
        String lexemaLimpio = (reg.getLexema() != null) 
            ? reg.getLexema().replace("\r\n", "\\n").replace("\n", "\\n").replace("\t", "\\t")
            : "";

        // Formateo del valor numérico (solo para constantes o cuando corresponda) 
        String valorStr = "-"; 
        if (reg.getTipoToken() != null && (reg.getTipoToken().contains("CTE") || reg.getValorNum() != 0.0)) { 
            double v = reg.getValorNum(); 
            if (reg.getTipoToken().equals("CTE_ENTERA") || reg.getTipoToken().equals("USHORTINT") || reg.getTipoToken().equals("CTE_USHORT")) {
                valorStr = String.valueOf((long) v); // Imprime "250" sin ".0"
            } else if (Math.abs(v) >= 1e6 || (Math.abs(v) < 1e-3 && v != 0.0)) {
                valorStr = String.format("%e", v);
            } else {
                valorStr = String.valueOf(v);
            }
        }
        
        // Atributos semánticos asignados en TP2 
        String tipoStr = (reg.getTipoToken() != null) ? reg.getTipoToken() : "-"; 
        String usoStr = (reg.getUso() != null) ? reg.getUso() : "-";

        // Impresión formateada  
        System.out.printf("%-30s | %-10d | %-6d | %-6d | %-12s | %-10s | %-10s%n", 
                    lexemaLimpio, reg.getIdToken(), reg.getNroLinea(), reg.getLongitud(), valorStr, tipoStr, usoStr);
    }
}