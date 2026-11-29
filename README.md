# Compilador - Trabajo Práctico 4 (Grupo 34)

## Requisitos
* **Java Runtime Environment (JRE)** o **Java Development Kit (JDK)** versión 8 o superior.

## Ejecución del compilador

1. Abrir una consola de comandos o terminal en la raíz del proyecto (donde se encuentra `compilador.jar`).
2. Ejecutar el compilador pasando como argumento la ruta al archivo de código fuente:

```bash
java -jar compilador.jar <ruta_al_archivo_fuente>
```

### Ejemplos de uso

* **Windows (CMD / PowerShell):**
  ```cmd
  java -jar compilador.jar casos_de_prueba\01_prueba_correcto.txt
  ```

* **Linux / macOS (Terminal):**
  ```bash
  java -jar compilador.jar casos_de_prueba/01_prueba_correcto.txt
  ```

## Archivo de salida generado

Si el código fuente no presenta errores léxicos, sintácticos ni semánticos, se generará automáticamente en el directorio actual el código assembler en formato WebAssembly Textual:

```text
salida.wat
```