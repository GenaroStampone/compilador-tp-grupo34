//### This file created by BYACC 1.8(/Java extension  1.15)
//### Java capabilities added 7 Jan 97, Bob Jamison
//### Updated : 27 Nov 97  -- Bob Jamison, Joe Nieten
//###           01 Jan 98  -- Bob Jamison -- fixed generic semantic constructor
//###           01 Jun 99  -- Bob Jamison -- added Runnable support
//###           06 Aug 00  -- Bob Jamison -- made state variables class-global
//###           03 Jan 01  -- Bob Jamison -- improved flags, tracing
//###           16 May 01  -- Bob Jamison -- added custom stack sizing
//###           04 Mar 02  -- Yuval Oren  -- improved java performance, added options
//###           14 Mar 02  -- Tomas Hurka -- -d support, static initializer workaround
//### Please send bug reports to tom@hukatronic.cz
//### static char yysccsid[] = "@(#)yaccpar	1.8 (Berkeley) 01/20/90";






//#line 2 "gramatica.y"
import java.util.*;
@SuppressWarnings("unchecked")
//#line 20 "Parser.java"




public class Parser
{

boolean yydebug;        //do I want debug output?
int yynerrs;            //number of errors so far
int yyerrflag;          //was there an error?
int yychar;             //the current working character

//########## MESSAGES ##########
//###############################################################
// method: debug
//###############################################################
void debug(String msg)
{
  if (yydebug)
    System.out.println(msg);
}

//########## STATE STACK ##########
final static int YYSTACKSIZE = 500;  //maximum stack size
int statestk[] = new int[YYSTACKSIZE]; //state stack
int stateptr;
int stateptrmax;                     //highest index of stackptr
int statemax;                        //state when highest index reached
//###############################################################
// methods: state stack push,pop,drop,peek
//###############################################################
final void state_push(int state)
{
  try {
		stateptr++;
		statestk[stateptr]=state;
	 }
	 catch (ArrayIndexOutOfBoundsException e) {
     int oldsize = statestk.length;
     int newsize = oldsize * 2;
     int[] newstack = new int[newsize];
     System.arraycopy(statestk,0,newstack,0,oldsize);
     statestk = newstack;
     statestk[stateptr]=state;
  }
}
final int state_pop()
{
  return statestk[stateptr--];
}
final void state_drop(int cnt)
{
  stateptr -= cnt; 
}
final int state_peek(int relative)
{
  return statestk[stateptr-relative];
}
//###############################################################
// method: init_stacks : allocate and prepare stacks
//###############################################################
final boolean init_stacks()
{
  stateptr = -1;
  val_init();
  return true;
}
//###############################################################
// method: dump_stacks : show n levels of the stacks
//###############################################################
void dump_stacks(int count)
{
int i;
  System.out.println("=index==state====value=     s:"+stateptr+"  v:"+valptr);
  for (i=0;i<count;i++)
    System.out.println(" "+i+"    "+statestk[i]+"      "+valstk[i]);
  System.out.println("======================");
}


//########## SEMANTIC VALUES ##########
//public class ParserVal is defined in ParserVal.java


String   yytext;//user variable to return contextual strings
ParserVal yyval; //used to return semantic vals from action routines
ParserVal yylval;//the 'lval' (result) I got from yylex()
ParserVal valstk[];
int valptr;
//###############################################################
// methods: value stack push,pop,drop,peek.
//###############################################################
void val_init()
{
  valstk=new ParserVal[YYSTACKSIZE];
  yyval=new ParserVal();
  yylval=new ParserVal();
  valptr=-1;
}
void val_push(ParserVal val)
{
  if (valptr>=YYSTACKSIZE)
    return;
  valstk[++valptr]=val;
}
ParserVal val_pop()
{
  if (valptr<0)
    return new ParserVal();
  return valstk[valptr--];
}
void val_drop(int cnt)
{
int ptr;
  ptr=valptr-cnt;
  if (ptr<0)
    return;
  valptr = ptr;
}
ParserVal val_peek(int relative)
{
int ptr;
  ptr=valptr-relative;
  if (ptr<0)
    return new ParserVal();
  return valstk[ptr];
}
final ParserVal dup_yyval(ParserVal val)
{
  ParserVal dup = new ParserVal();
  dup.ival = val.ival;
  dup.dval = val.dval;
  dup.sval = val.sval;
  dup.obj = val.obj;
  return dup;
}
//#### end semantic value section ####
public final static short ID=257;
public final static short CTE_USHORT=258;
public final static short CTE_DOUBLEF=259;
public final static short CADENA=260;
public final static short IF=261;
public final static short ELSE=262;
public final static short END_IF=263;
public final static short BEGIN=264;
public final static short END=265;
public final static short POUT=266;
public final static short WHILE=267;
public final static short REPEAT=268;
public final static short TYPEDEF=269;
public final static short PRIVATE=270;
public final static short FRIEND=271;
public final static short EXTENDS=272;
public final static short CLASS=273;
public final static short FUNCTION=274;
public final static short RET=275;
public final static short USHORTINT=276;
public final static short DOUBLEF=277;
public final static short ASIGNACION=278;
public final static short COMP_IGUAL=279;
public final static short COMP_DIST=280;
public final static short CORCHETE_IZQ=281;
public final static short CORCHETE_DER=282;
public final static short COMP_MAYOR_IGUAL=283;
public final static short COMP_MENOR_IGUAL=284;
public final static short UMINUS=285;
public final static short YYERRCODE=256;
final static short yylhs[] = {                           -1,
    0,    1,    1,    2,    2,    4,    4,    4,    4,    4,
    9,    9,    9,   10,   10,    5,    6,   11,   11,   12,
   12,    8,   14,   14,   15,   15,    7,   16,   17,   18,
   18,   19,   19,   19,   19,   19,   19,   20,   20,   20,
   20,   21,   21,    3,    3,   22,   22,   22,   22,   22,
   22,   23,   23,   25,   25,   30,   30,   26,   31,   26,
   26,   27,   24,   24,   24,   29,   32,   32,   32,   32,
   32,   32,   28,   28,   28,   28,   28,   28,   28,   28,
   28,   28,   28,   28,   33,   33,   33,   34,   34,   35,
   35,   36,   36,   13,   13,
};
final static short yylen[] = {                            2,
    7,    1,    0,    2,    0,    1,    1,    1,    1,    2,
    1,    1,    1,    1,    3,    3,    7,    1,    3,    1,
    2,    6,    6,    6,    2,    4,    2,    2,    4,    2,
    0,    3,    4,    6,    3,    3,    2,    6,    7,    5,
    6,    1,    4,    2,    0,    1,    2,    1,    1,    1,
    2,    4,    7,    8,    8,    2,    0,    6,    0,    6,
    4,    5,    4,    4,    3,    3,    1,    1,    1,    1,
    1,    1,    3,    3,    3,    3,    2,    3,    3,    5,
    7,    4,    1,    1,    1,    1,    2,    1,    3,    3,
    0,    1,    3,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    2,    5,    0,    0,   13,   45,    0,    0,
   11,   12,    4,    6,    7,    8,    9,    0,    5,    0,
   10,    0,    0,   28,   14,    0,    0,    0,   31,   27,
    0,    0,    0,    0,    0,    0,    0,   44,   46,    0,
   48,   49,   50,    0,    0,   16,    0,   45,    0,   51,
    0,    0,    0,    1,    0,    0,    0,    0,   47,    0,
    0,   15,    0,    0,    0,    0,    0,    0,    0,   30,
    5,    0,   94,   95,    0,    0,   84,    0,    0,    0,
    0,    0,   65,    0,    0,    0,    0,    0,    0,   18,
   20,    0,    0,    0,    0,   37,   29,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,   77,    0,
    0,    0,    0,    0,   52,    0,   67,   68,   69,   70,
   71,   72,    0,    0,   63,   64,   45,   61,   42,    0,
    0,   21,    0,    0,   24,   25,    0,   23,   22,    0,
    0,    0,   35,   36,    0,    0,   32,   45,    0,   85,
    0,   86,   79,    0,    0,    0,   78,    0,    0,   75,
   76,    0,    0,    0,    0,    0,    0,   62,   17,   19,
    0,    0,    0,   33,    0,    0,    0,   82,   87,    0,
    0,    0,    0,    0,    0,    0,   58,   60,   26,    0,
    0,   40,    0,    0,    0,    0,   80,    0,   53,   56,
    0,    0,   43,   41,    0,   38,   34,   92,    0,    0,
   54,   55,   39,   90,    0,   81,   93,
};
final static short yydgoto[] = {                          2,
    4,    5,   22,   13,   14,   15,   16,   17,   93,   27,
   89,   90,   77,   19,   94,   20,   30,   49,   70,   71,
  128,  129,   39,   40,   41,   42,   43,   80,   81,  185,
  167,  123,  153,  155,  197,  209,
};
final static short yysindex[] = {                      -181,
   29,    0,    0,    0, -155,   47,    0,    0, -134, -122,
    0,    0,    0,    0,    0,    0,    0, -192,    0, -119,
    0, -137,   90,    0,    0, -101,   33, -107,    0,    0,
  102, -168,  127,  109,  140,  -35,  153,    0,    0,  138,
    0,    0,    0,  -82,  161,    0,  -52,    0, -117,    0,
  -28,  -28,  -28,    0,   23,  -61,  -28,  -28,    0,   15,
 -177,    0,   48,  158,  160, -160,  -45,  -32, -191,    0,
    0,   -6,    0,    0,  -28,  -28,    0,  173,  -10,    7,
  186,  194,    0,  265,   60,  210,  314, -172,  -30,    0,
    0,  230,   19,  103,  218,    0,    0, -176,  219,   82,
  239,   27,  114,  -92,  -28,   -3,  -28,   28,    0,  322,
  -28,  -28,  -28,  -28,    0,   10,    0,    0,    0,    0,
    0,    0,  -28,   60,    0,    0,    0,    0,    0,   26,
  236,    0,  242,   15,    0,    0, -160,    0,    0,  249,
   41,  119,    0,    0, -160,  278,    0,    0,   14,    0,
 -172,    0,    0,  328,  146,  279,    0,   95,   95,    0,
    0,  -28,  328,   58,   72,   60,   60,    0,    0,    0,
   65, -160,  285,    0,  150, -160,   75,    0,    0,  -28,
   49,  -28,  181,   60,  -53,  275,    0,    0,    0,  165,
 -160,    0,  192,  286,  328, -172,    0,  193,    0,    0,
  287,   93,    0,    0,  203,    0,    0,    0,  -29,   49,
    0,    0,    0,    0, -172,    0,    0,
};
final static short yyrindex[] = {                         0,
  -81,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  -41,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  130,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   87,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  130,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  216,    0,    0,    0,  -21,  -14,    0,
    0,    0,  311,   36,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
  -34,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,  223,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  -34,
    0,    0,    0,    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
    0,   34,  -12,    0,    0,    0,    0,    0,   42,    5,
    0,  224,  -44,    0,  -87,    0,    0,    0,    0,    0,
  -73,   21,    0,    0,    0,    0,    0,   20,  303,    0,
    0,    0,    0,  184,  162,    0,
};
final static int YYTABLESIZE=375;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         83,
   83,   83,   83,   83,   57,   83,   91,   91,   91,   91,
   91,   76,   91,  134,  215,   91,   75,   83,   83,   73,
   83,   73,   73,   73,   91,   91,   74,   91,   74,   74,
   74,  113,  111,  107,  112,   63,  114,   73,   73,  108,
   73,  151,   38,  132,   74,   74,   18,   74,  113,  111,
  164,  112,   28,  114,  106,  113,  111,  175,  112,   88,
  114,  152,   76,   83,   25,  101,  122,   75,  121,   18,
   78,   79,  100,  103,   84,    1,   47,   87,   92,    7,
  140,   26,  102,   38,  190,   73,   74,    3,  193,   91,
   69,   46,  187,  188,  109,  110,    7,  141,   11,   12,
    6,    7,  142,  205,  104,   21,  179,   98,    8,   51,
  200,  202,   52,    9,  165,   11,   12,   10,   31,   32,
   11,   12,   23,   33,  149,   47,  154,   34,   35,   36,
  158,  159,  160,  161,   24,  177,  113,   37,   64,    7,
  144,  114,  163,  138,   29,   18,  137,   65,    6,    7,
   44,  208,   66,   67,   68,   45,   48,   47,   11,   12,
   50,    9,   47,    6,    7,   10,   53,   54,   11,   12,
  217,  148,  147,   14,    3,    3,    9,  174,  171,   55,
   10,  183,    3,   11,   12,   38,  181,    3,   14,  180,
  192,    3,   58,  137,    3,    3,   59,   38,   60,  195,
   61,  154,   31,   32,   62,  204,   85,   33,  137,  201,
  127,   99,   35,   36,  113,  111,   96,  112,   97,  114,
   56,   37,  113,  111,   25,  112,  124,  114,   72,   73,
   74,  115,  206,  210,  125,  137,  180,   83,   83,  199,
   83,   83,   83,  213,   91,   91,  137,   91,   91,   91,
  130,  133,  214,  150,   73,   74,   88,   73,   73,   88,
   73,   73,   73,   89,   74,   74,   89,   74,   74,   74,
  135,  116,   73,   74,  105,  136,  139,  143,  145,   72,
   73,   74,   82,  146,  156,  117,  118,  162,  172,  119,
  120,   57,   57,  166,  168,  178,   57,  173,   57,   57,
  169,   57,   57,   31,   32,  126,  113,  111,   33,  112,
   57,  114,   95,   35,   36,   31,   32,  176,  182,  184,
   33,  189,   37,  127,  191,   35,   36,   31,   32,  196,
   31,   32,   33,  203,   37,   33,  186,   35,   36,  194,
   35,   36,   59,   59,  207,  211,   37,   59,  212,   37,
   59,   66,   59,   59,  131,  113,  111,  170,  112,   86,
  114,   59,  157,  113,  111,  198,  112,    0,  114,  113,
  111,  216,  112,    0,  114,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         41,
   42,   43,   44,   45,   40,   47,   41,   42,   43,   44,
   45,   40,   47,   44,   44,   60,   45,   59,   60,   41,
   62,   43,   44,   45,   59,   60,   41,   62,   43,   44,
   45,   42,   43,   40,   45,   48,   47,   59,   60,   46,
   62,   45,   22,   88,   59,   60,    5,   62,   42,   43,
  124,   45,   19,   47,   61,   42,   43,  145,   45,   45,
   47,  106,   40,   41,  257,  257,   60,   45,   62,   28,
   51,   52,   68,   69,   55,  257,   44,   58,  256,  257,
  257,  274,  274,   63,  172,  258,  259,   59,  176,  134,
   49,   59,  166,  167,   75,   76,  257,  274,  276,  277,
  256,  257,   98,  191,   71,   59,  151,   66,  264,  278,
  184,  185,  281,  269,  127,  276,  277,  273,  256,  257,
  276,  277,  257,  261,  105,   44,  107,  265,  266,  267,
  111,  112,  113,  114,  257,  148,   42,  275,  256,  257,
   59,   47,  123,   41,  264,  104,   44,  265,  256,  257,
   61,  196,  270,  271,  272,  257,  264,   44,  276,  277,
   59,  269,   44,  256,  257,  273,   40,   59,  276,  277,
  215,  264,   59,   44,  256,  257,  269,   59,  137,   40,
  273,  162,  264,  276,  277,  165,   41,  269,   59,   44,
   41,  273,   40,   44,  276,  277,   59,  177,  281,  180,
   40,  182,  256,  257,  257,   41,  268,  261,   44,  263,
  264,  257,  266,  267,   42,   43,   59,   45,   59,   47,
  256,  275,   42,   43,  257,   45,   41,   47,  257,  258,
  259,   59,   41,   41,   41,   44,   44,  279,  280,   59,
  282,  283,  284,   41,  279,  280,   44,  282,  283,  284,
   41,  282,  282,  257,  258,  259,   41,  279,  280,   44,
  282,  283,  284,   41,  279,  280,   44,  282,  283,  284,
   41,  282,  258,  259,  281,  257,   59,   59,   40,  257,
  258,  259,  260,  257,  257,  279,  280,  278,   40,  283,
  284,  256,  257,  268,   59,  282,  261,  257,  263,  264,
   59,  266,  267,  256,  257,   41,   42,   43,  261,   45,
  275,   47,  265,  266,  267,  256,  257,   40,   40,  262,
  261,  257,  275,  264,   40,  266,  267,  256,  257,  281,
  256,  257,  261,   59,  275,  261,  265,  266,  267,  265,
  266,  267,  256,  257,   59,   59,  275,  261,  256,  275,
  264,   41,  266,  267,   41,   42,   43,  134,   45,   57,
   47,  275,   41,   42,   43,  182,   45,   -1,   47,   42,
   43,  210,   45,   -1,   47,
};
}
final static short YYFINAL=2;
final static short YYMAXTOKEN=285;
final static String yyname[] = {
"end-of-file",null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,"'('","')'","'*'","'+'","','",
"'-'","'.'","'/'",null,null,null,null,null,null,null,null,null,null,null,"';'",
"'<'","'='","'>'",null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,null,
null,null,null,null,null,null,"ID","CTE_USHORT","CTE_DOUBLEF","CADENA","IF",
"ELSE","END_IF","BEGIN","END","POUT","WHILE","REPEAT","TYPEDEF","PRIVATE",
"FRIEND","EXTENDS","CLASS","FUNCTION","RET","USHORTINT","DOUBLEF","ASIGNACION",
"COMP_IGUAL","COMP_DIST","CORCHETE_IZQ","CORCHETE_DER","COMP_MAYOR_IGUAL",
"COMP_MENOR_IGUAL","UMINUS",
};
final static String yyrule[] = {
"$accept : programa",
"programa : ID fin_cabecera bloque_declarativo BEGIN lista_sentencias END ';'",
"fin_cabecera : ';'",
"fin_cabecera :",
"bloque_declarativo : bloque_declarativo declaracion",
"bloque_declarativo :",
"declaracion : declaracion_variables",
"declaracion : declaracion_typedef",
"declaracion : declaracion_clase",
"declaracion : declaracion_funcion",
"declaracion : error ';'",
"type_specifier : USHORTINT",
"type_specifier : DOUBLEF",
"type_specifier : ID",
"lista_variables : ID",
"lista_variables : lista_variables ',' ID",
"declaracion_variables : type_specifier lista_variables ';'",
"declaracion_typedef : TYPEDEF ID '=' CORCHETE_IZQ lista_valores CORCHETE_DER ';'",
"lista_valores : valor_enum",
"lista_valores : lista_valores ',' valor_enum",
"valor_enum : constante",
"valor_enum : '-' constante",
"declaracion_funcion : cabecera_funcion bloque_declarativo BEGIN lista_sentencias END ';'",
"cabecera_funcion : type_specifier FUNCTION ID '(' lista_parametros_formales ')'",
"cabecera_funcion : type_specifier FUNCTION ID '(' error ')'",
"lista_parametros_formales : type_specifier ID",
"lista_parametros_formales : lista_parametros_formales ',' type_specifier ID",
"declaracion_clase : encabezado_clase cuerpo_clase",
"encabezado_clase : CLASS ID",
"cuerpo_clase : BEGIN lista_miembros END ';'",
"lista_miembros : lista_miembros miembro_clase",
"lista_miembros :",
"miembro_clase : type_specifier lista_variables ';'",
"miembro_clase : PRIVATE type_specifier lista_variables ';'",
"miembro_clase : cabecera_metodo bloque_declarativo BEGIN lista_sentencias END ';'",
"miembro_clase : FRIEND ID ';'",
"miembro_clase : EXTENDS lista_variables ';'",
"miembro_clase : error ';'",
"cabecera_metodo : type_specifier FUNCTION ID '(' lista_parametros_formales ')'",
"cabecera_metodo : PRIVATE type_specifier FUNCTION ID '(' lista_parametros_formales ')'",
"cabecera_metodo : type_specifier ID '(' lista_parametros_formales ')'",
"cabecera_metodo : PRIVATE type_specifier ID '(' lista_parametros_formales ')'",
"bloque_compuesto : sentencia",
"bloque_compuesto : BEGIN lista_sentencias END ';'",
"lista_sentencias : lista_sentencias sentencia",
"lista_sentencias :",
"sentencia : asignacion",
"sentencia : salida_pout ';'",
"sentencia : sentencia_if",
"sentencia : sentencia_while",
"sentencia : sentencia_retorno",
"sentencia : error ';'",
"asignacion : ID ASIGNACION expresion ';'",
"asignacion : ID CORCHETE_IZQ expresion CORCHETE_DER ASIGNACION expresion ';'",
"sentencia_if : IF '(' condicion ')' bloque_compuesto rama_else END_IF ';'",
"sentencia_if : IF '(' condicion ')' bloque_compuesto rama_else bloque_compuesto error",
"rama_else : ELSE bloque_compuesto",
"rama_else :",
"sentencia_while : WHILE '(' condicion ')' REPEAT bloque_compuesto",
"$$1 :",
"sentencia_while : WHILE '(' condicion ')' $$1 bloque_compuesto",
"sentencia_while : WHILE error REPEAT bloque_compuesto",
"sentencia_retorno : RET '(' expresion ')' ';'",
"salida_pout : POUT '(' CADENA ')'",
"salida_pout : POUT '(' expresion ')'",
"salida_pout : POUT '(' ')'",
"condicion : expresion comparador expresion",
"comparador : COMP_IGUAL",
"comparador : COMP_DIST",
"comparador : COMP_MAYOR_IGUAL",
"comparador : COMP_MENOR_IGUAL",
"comparador : '>'",
"comparador : '<'",
"expresion : expresion '+' expresion",
"expresion : expresion '-' expresion",
"expresion : expresion '*' expresion",
"expresion : expresion '/' expresion",
"expresion : '-' expresion",
"expresion : '(' expresion ')'",
"expresion : ID '=' valor_asignable",
"expresion : ID '(' lista_expresiones ')' orden_opcional",
"expresion : ID '.' ID '(' lista_expresiones ')' orden_opcional",
"expresion : ID CORCHETE_IZQ expresion CORCHETE_DER",
"expresion : ID",
"expresion : constante",
"valor_asignable : ID",
"valor_asignable : constante",
"valor_asignable : '-' constante",
"lista_expresiones : expresion",
"lista_expresiones : lista_expresiones ',' expresion",
"orden_opcional : CORCHETE_IZQ lista_orden CORCHETE_DER",
"orden_opcional :",
"lista_orden : constante",
"lista_orden : lista_orden ',' constante",
"constante : CTE_USHORT",
"constante : CTE_DOUBLEF",
};

//#line 683 "gramatica.y"

/* ============================================================================
   CÓDIGO JAVA DE SOPORTE DEL PARSER
   ========================================================================== */

private AnalizadorLexico lexico;
private TablaDeSimbolos ts;
private GeneradorCodigoIntermedio gen;
private ControlAmbitos controlAmbitos;
private boolean huboError = false;
private boolean modoSilencioso = false;
private final List<String> erroresSintacticos = new ArrayList<>();
private final List<String> estructurasDetectadas = new ArrayList<>();
private final Deque<String> pilaTiposRetorno = new ArrayDeque<>();
private final Deque<RegistroTS> pilaClases = new ArrayDeque<>();
private final Deque<String> pilaAmbitosClase = new ArrayDeque<>();
private final Map<String, NodoArbol> cuerposFunciones = new LinkedHashMap<>();

public Parser(AnalizadorLexico lexico, TablaDeSimbolos ts) {
    this.lexico = lexico;
    this.ts = ts;
    this.gen = new GeneradorCodigoIntermedio(ts);
    this.controlAmbitos = new ControlAmbitos();
}

private int yylex() {
    int token = lexico.yylex();
    this.yylval = (lexico.yylval != null) ? lexico.yylval : new ParserVal();
    return token;
}

public void yyerror(String msg) {
    this.huboError = true;
    String lexema = "";
    if (yylval != null && yylval.obj instanceof RegistroTS) {
        lexema = ((RegistroTS) yylval.obj).getLexema();
    }
    String tokenNombre;
    if (yychar >= 0 && yychar < yyname.length && yyname[yychar] != null) {
        tokenNombre = yyname[yychar];
    } else if (!lexema.isEmpty()) {
        tokenNombre = lexema;
    } else {
        tokenNombre = "TOKEN_INESPERADO";
    }
    String err = "Línea " + lexico.getNroLinea() + ": Error Sintáctico (token: "
            + tokenNombre + "): " + msg;
    erroresSintacticos.add(err);
    if (!modoSilencioso) System.err.println(err);
}

public void setModoSilencioso(boolean valor) {
    this.modoSilencioso = valor;
}

public boolean huboError() {
    return huboError || !erroresSintacticos.isEmpty();
}

public List<String> getErroresSintacticos() {
    return new ArrayList<>(erroresSintacticos);
}

public List<String> getEstructurasDetectadas() {
    return new ArrayList<>(estructurasDetectadas);
}

public GeneradorCodigoIntermedio getGenerador() {
    return gen;
}

public TablaDeSimbolos getTablaSimbolos() {
    return ts;
}

public Map<String, NodoArbol> getCuerposFunciones() {
    return new LinkedHashMap<>(cuerposFunciones);
}

private void registrarEstructura(String nombre) {
    estructurasDetectadas.add(nombre);
}

private void errorSemantico(String mensaje) {
    gen.registrarErrorSemantico(lexico.getNroLinea(), mensaje);
    huboError = true;
}

private NodoArbol secuencia(NodoArbol a, NodoArbol b) {
    if (a == null) return b;
    if (b == null) return a;
    return gen.crearNodoAST(";", a, b);
}

private NodoArbol crearRetorno(NodoArbol expr, String tipoFuncion) {
    NodoArbol ret = gen.crearNodoAST("RET", expr, null);
    if (expr == null) {
        ret.setTipoToken(tipoFuncion);
        return ret;
    }
    String tExpr = gen.obtenerTipoDato(expr);
    String baseEsperada = gen.tipoBaseDe(tipoFuncion, controlAmbitos.getAmbitoActual());
    String baseExpr = gen.tipoBaseDe(tExpr, (expr != null && expr.getRegTS() != null) ? expr.getRegTS().getAmbito() : controlAmbitos.getAmbitoActual());
    if (baseEsperada.equals("DOUBLEF") && baseExpr.equals("USHORTINT")) {
        NodoArbol conv = gen.crearNodoAST("ItoD", expr, null);
        conv.setTipoToken("DOUBLEF");
        ret.setIzq(conv);
        ret.setTipoToken("DOUBLEF");
    } else if (baseEsperada.equals("USHORTINT") && baseExpr.equals("DOUBLEF")) {
        errorSemantico("La función retorna ushortint y se encontró una expresión doublef.");
        ret.setTipoToken("USHORTINT");
    } else if (!baseEsperada.equals(baseExpr)) {
        errorSemantico("Tipo de retorno incompatible: se esperaba '" + tipoFuncion + "' y se recibió '" + tExpr + "'.");
        ret.setTipoToken(tipoFuncion);
    } else {
        ret.setTipoToken(tipoFuncion);
    }
    return ret;
}

private String tipoCanonico(String tipo) {
    if (tipo == null) return null;
    if (tipo.equalsIgnoreCase("USHORTINT")) return "USHORTINT";
    if (tipo.equalsIgnoreCase("DOUBLEF")) return "DOUBLEF";
    return tipo;
}

private RegistroTS resolverTipoDeclaracion(String tipo) {
    String canonico = tipoCanonico(tipo);
    if ("USHORTINT".equals(canonico) || "DOUBLEF".equals(canonico)) {
        return null;
    }
    RegistroTS reg = ts.buscarTipoVisible(tipo, controlAmbitos.getJerarquiaBusqueda(tipo));
    if (reg == null) {
        errorSemantico("El tipo '" + tipo + "' no está declarado o no es visible.");
    }
    return reg;
}

private ArrayList<RegistroTS> declararListaVariables(String tipo, List<RegistroTS> lista, int nroLinea, String visibilidad) {
    ArrayList<RegistroTS> resultado = new ArrayList<>();
    if (lista == null) return resultado;

    String tipoResuelto = tipoCanonico(tipo);
    RegistroTS tipoReg = resolverTipoDeclaracion(tipo);
    boolean esClase = tipoReg != null && "nombre_clase".equalsIgnoreCase(tipoReg.getUso());
    if (esClase) {
        tipoResuelto = tipoReg.getNombreSimple();
    } else if (tipoReg != null && tipoReg.esTipoEnum()) {
        tipoResuelto = tipoReg.getNombreSimple();
    }

    String ambito = controlAmbitos.getAmbitoActual();
    boolean dentroDeClase = !pilaAmbitosClase.isEmpty()
            && pilaAmbitosClase.peek().equals(ambito);

    for (RegistroTS original : lista) {
        String nombre = original.getLexema();
        String clave = nombre + ":" + ambito;
        if (ts.buscar(clave) != null) {
            errorSemantico("El símbolo '" + nombre + "' ya fue declarado en el ámbito actual.");
            continue;
        }
        String uso;
        if (dentroDeClase) {
            uso = "atributo";
        } else if (esClase) {
            uso = "objeto";
        } else {
            uso = "variable";
        }
        RegistroTS reg = ts.registrarVariable(clave, tipoResuelto, uso);
        reg.setNroLinea(original.getNroLinea() > 0 ? original.getNroLinea() : nroLinea);
        if (dentroDeClase) {
            reg.setVisibilidad(visibilidad);
            RegistroTS clase = pilaClases.peek();
            if (clase != null) clase.agregarAtributo(reg);
        }
        resultado.add(reg);
    }
    return resultado;
}

private InfoFuncion abrirFuncion(String tipoRetorno, RegistroTS regID,
        List<ParametroFormal> parametros, String uso, String visibilidad) {
    String nombre = regID.getLexema();
    String ambitoPadre = controlAmbitos.getAmbitoActual();
    String clave = nombre + ":" + ambitoPadre;

    if (ts.buscar(clave) != null) {
        errorSemantico("La función o método '" + nombre + "' ya fue declarado en el ámbito actual.");
    }

    RegistroTS regFunc = ts.registrarFuncion(clave, tipoRetorno, uso, null);
    regFunc.setNroLinea(regID.getNroLinea());
    regFunc.setVisibilidad(visibilidad);
    for (ParametroFormal p : parametros) {
        regFunc.agregarParametroFormal(p);
    }

    pilaTiposRetorno.push(tipoRetorno);
    controlAmbitos.abrirAmbito(nombre);

    for (ParametroFormal p : parametros) {
        String claveParam = p.getNombre() + ":" + controlAmbitos.getAmbitoActual();
        if (ts.buscar(claveParam) != null) {
            errorSemantico("Parámetro redeclarado '" + p.getNombre() + "'.");
        } else {
            RegistroTS regParam = ts.registrarVariable(claveParam, tipoCanonico(p.getTipo()), "parametro");
            regParam.setNroLinea(regID.getNroLinea());
        }
    }

    return new InfoFuncion(regFunc, tipoRetorno, nombre, ambitoPadre);
}

private NodoArbol cerrarFuncion(InfoFuncion info, NodoArbol decls, NodoArbol cuerpo) {
    if (!pilaTiposRetorno.isEmpty()) pilaTiposRetorno.pop();
    controlAmbitos.cerrarAmbito();
    NodoArbol nodo = gen.crearNodoAST("FUNC", decls, cuerpo);
    nodo.setInfo(info);
    nodo.setTipoToken(info.getTipoRetorno());
    cuerposFunciones.put(info.getRegistro().getLexema(), nodo);
    if (!pilaClases.isEmpty() && !pilaAmbitosClase.isEmpty()
            && pilaAmbitosClase.peek().equals(info.getAmbitoPadre())) {
        pilaClases.peek().agregarMetodo(nodo);
    }
    return nodo;
}

private void procesarHerencia(List<RegistroTS> padres) {
    if (pilaClases.isEmpty() || padres == null) return;
    RegistroTS clase = pilaClases.peek();
    String claveActual = clase.getNombreSimple();
    for (RegistroTS padre : padres) {
        String nombrePadre = padre.getLexema();
        RegistroTS regPadre = ts.buscar(nombrePadre + ":main");
        if (regPadre == null) regPadre = ts.buscar(nombrePadre);
        if (regPadre == null || !"nombre_clase".equalsIgnoreCase(regPadre.getUso())) {
            errorSemantico("La clase base '" + nombrePadre + "' no está declarada o no es visible.");
        } else if (claveActual.equals(nombrePadre)
                || ts.esHerenciaCircular(regPadre.getLexema(), clase.getLexema())) {
            errorSemantico("Herencia circular detectada con la clase '" + nombrePadre + "'.");
        } else if (clase.getClasesHeredadas().contains(nombrePadre)) {
            errorSemantico("La clase base '" + nombrePadre + "' está duplicada en la cláusula extends.");
        } else {
            clase.agregarClaseHeredada(nombrePadre);
        }
    }
}

private void registrarAmigo(String nombreAmigo) {
    if (pilaClases.isEmpty()) {
        errorSemantico("La declaración 'friend' solo es válida dentro de una clase.");
        return;
    }

    RegistroTS regAmigo = ts.buscar(nombreAmigo + ":main");
    if (regAmigo == null) {
      regAmigo = ts.buscar(nombreAmigo);
    }

    if (regAmigo == null || regAmigo.getUso() == null) { 
      errorSemantico("La entidad '" + nombreAmigo 
        + "' declarada como friend no existe o no ha sido declarada previamente como clase o función."); 
      return;
    }

    String uso = regAmigo.getUso();
    boolean esValido = uso.equalsIgnoreCase("nombre_clase")
                    || uso.equalsIgnoreCase("nombre_funcion")
                    || uso.equalsIgnoreCase("metodo");
    
    if (!esValido) {
      errorSemantico("La entidad '" + nombreAmigo
          + "' declarada como friend no es una clase ni una función (uso: " + uso + ").");
      return;
    }

    pilaClases.peek().agregarAmigo(nombreAmigo);
}

private boolean verificarPermisoPosicional(RegistroTS regObjeto, NodoArbol indice) {
    if (indice != null) { 
      String ambitoIndice = (indice.getRegTS() != null) ? indice.getRegTS().getAmbito() : controlAmbitos.getAmbitoActual();
      String tipo = gen.tipoBaseDe(gen.obtenerTipoDato(indice), ambitoIndice); 
      if (tipo != null && !tipo.equalsIgnoreCase("USHORTINT")) { 
        return true; 
      } 
    }
    RegistroTS cte = obtenerConstante(indice);
    if (cte == null) return true; // el chequeo exacto de índice variable se hace al ejecutar
    int pos = (int) cte.getValorNum();
    if ("UMINUS".equals(indice.getEtiqueta())) pos = -pos;
    RegistroTS attr = ts.obtenerAtributoPosicional(regObjeto.getTipoToken(), pos);
    if (attr == null) return true;
    RegistroTS clase = ts.buscar(regObjeto.getTipoToken() + ":main");
    return ts.tienePermisoAcceso(clase, attr, controlAmbitos.getAmbitoActual());
}

private RegistroTS obtenerConstante(NodoArbol nodo) {
    if (nodo == null) return null;
    RegistroTS reg = nodo.getRegTS();
    if (reg != null && (reg.getIdToken() == CTE_USHORT || reg.getIdToken() == CTE_DOUBLEF)) {
        return reg;
    }
    if ("UMINUS".equals(nodo.getEtiqueta())) return obtenerConstante(nodo.getIzq());
    return null;
}

private RegistroTS buscarVariableVisibilidad(String lexemaOriginal) {
    for (String clave : controlAmbitos.getJerarquiaBusqueda(lexemaOriginal)) {
        RegistroTS reg = ts.buscar(clave);
        if (reg != null && !"nombre_clase".equalsIgnoreCase(reg.getUso())
                && !"nombre_funcion".equalsIgnoreCase(reg.getUso())
                && !"metodo".equalsIgnoreCase(reg.getUso())
                && !"type_name".equalsIgnoreCase(reg.getUso())) {
            return reg;
        }
    }
    String ambito = controlAmbitos.getAmbitoActual();
    String[] partes = ambito.split(":");
    if (partes.length >= 2) {
        RegistroTS heredado = ts.buscarEnHerencia(partes[1], lexemaOriginal);
        if (heredado != null) return heredado;
    }
    return null;
}

private RegistroTS buscarFuncionVisible(String lexemaOriginal) {
    for (String clave : controlAmbitos.getJerarquiaBusqueda(lexemaOriginal)) {
        RegistroTS reg = ts.buscar(clave);
        if (reg != null && ("nombre_funcion".equalsIgnoreCase(reg.getUso())
                || "metodo".equalsIgnoreCase(reg.getUso()))) {
            return reg;
        }
    }
    String ambito = controlAmbitos.getAmbitoActual();
    String[] partes = ambito.split(":");
    if (partes.length >= 2) {
        RegistroTS heredado = ts.buscarMetodoEnHerencia(partes[1], lexemaOriginal);
        if (heredado != null) return heredado;
    }
    return null;
}

/* TP2 punto c: el léxico no conoce el signo. El Parser revalida el rango. */
private void aplicarSignoNegativo(ParserVal v) {
    if (v == null || !(v.obj instanceof NodoArbol)) return;
    NodoArbol nodo = (NodoArbol) v.obj;
    RegistroTS reg = nodo.getRegTS();
    if (reg == null) return;

    if (reg.getIdToken() == CTE_USHORT) {
        errorSemantico("La constante entera sin signo '" + reg.getLexema() + "' no admite valor negativo.");
        return;
    }
    if (reg.getIdToken() != CTE_DOUBLEF) return;

    String lexema = reg.getLexema();
    if (lexema.startsWith("-")) return;
    try {
        double valorNegativo = -Double.parseDouble(lexema.replace("d", "e").replace("D", "e"));
        if (!ts.verificarRangoDoublef(valorNegativo)) {
            errorSemantico("Constante doublef negativa fuera de rango: -" + lexema);
            return;
        }
        RegistroTS regNeg = ts.registrarConstanteNegativa(lexema, lexico.getNroLinea(), valorNegativo);
        NodoArbol hoja = new NodoArbol(regNeg);
        v.obj = hoja;
        v.sval = regNeg.getLexema();
    } catch (NumberFormatException e) {
        errorSemantico("Constante doublef negativa mal formada: -" + lexema);
    }
}

private void validarConstanteDoublef(ParserVal v) {
    if (v == null || !(v.obj instanceof RegistroTS)) return;
    RegistroTS reg = (RegistroTS) v.obj;
    try {
        double valor = Double.parseDouble(reg.getLexema().replace("d", "e").replace("D", "e"));
        if (!ts.verificarRangoDoublef(valor)) {
            errorSemantico("Constante doublef fuera de rango: " + reg.getLexema());
        }
    } catch (NumberFormatException e) {
        errorSemantico("Constante doublef mal formada: " + reg.getLexema());
    }
}
//#line 829 "Parser.java"
//###############################################################
// method: yylexdebug : check lexer state
//###############################################################
void yylexdebug(int state,int ch)
{
String s=null;
  if (ch < 0) ch=0;
  if (ch <= YYMAXTOKEN) //check index bounds
     s = yyname[ch];    //now get it
  if (s==null)
    s = "illegal-symbol";
  debug("state "+state+", reading "+ch+" ("+s+")");
}





//The following are now global, to aid in error reporting
int yyn;       //next next thing to do
int yym;       //
int yystate;   //current parsing state from state table
String yys;    //current token string


//###############################################################
// method: yyparse : parse input and execute indicated items
//###############################################################
int yyparse()
{
boolean doaction;
  init_stacks();
  yynerrs = 0;
  yyerrflag = 0;
  yychar = -1;          //impossible char forces a read
  yystate=0;            //initial state
  state_push(yystate);  //save it
  val_push(yylval);     //save empty value
  while (true) //until parsing is done, either correctly, or w/error
    {
    doaction=true;
    if (yydebug) debug("loop"); 
    //#### NEXT ACTION (from reduction table)
    for (yyn=yydefred[yystate];yyn==0;yyn=yydefred[yystate])
      {
      if (yydebug) debug("yyn:"+yyn+"  state:"+yystate+"  yychar:"+yychar);
      if (yychar < 0)      //we want a char?
        {
        yychar = yylex();  //get next token
        if (yydebug) debug(" next yychar:"+yychar);
        //#### ERROR CHECK ####
        if (yychar < 0)    //it it didn't work/error
          {
          yychar = 0;      //change it to default string (no -1!)
          if (yydebug)
            yylexdebug(yystate,yychar);
          }
        }//yychar<0
      yyn = yysindex[yystate];  //get amount to shift by (shift index)
      if ((yyn != 0) && (yyn += yychar) >= 0 &&
          yyn <= YYTABLESIZE && yycheck[yyn] == yychar)
        {
        if (yydebug)
          debug("state "+yystate+", shifting to state "+yytable[yyn]);
        //#### NEXT STATE ####
        yystate = yytable[yyn];//we are in a new state
        state_push(yystate);   //save it
        val_push(yylval);      //push our lval as the input for next rule
        yychar = -1;           //since we have 'eaten' a token, say we need another
        if (yyerrflag > 0)     //have we recovered an error?
           --yyerrflag;        //give ourselves credit
        doaction=false;        //but don't process yet
        break;   //quit the yyn=0 loop
        }

    yyn = yyrindex[yystate];  //reduce
    if ((yyn !=0 ) && (yyn += yychar) >= 0 &&
            yyn <= YYTABLESIZE && yycheck[yyn] == yychar)
      {   //we reduced!
      if (yydebug) debug("reduce");
      yyn = yytable[yyn];
      doaction=true; //get ready to execute
      break;         //drop down to actions
      }
    else //ERROR RECOVERY
      {
      if (yyerrflag==0)
        {
        yyerror("syntax error");
        yynerrs++;
        }
      if (yyerrflag < 3) //low error count?
        {
        yyerrflag = 3;
        while (true)   //do until break
          {
          if (stateptr<0)   //check for under & overflow here
            {
            yyerror("stack underflow. aborting...");  //note lower case 's'
            return 1;
            }
          yyn = yysindex[state_peek(0)];
          if ((yyn != 0) && (yyn += YYERRCODE) >= 0 &&
                    yyn <= YYTABLESIZE && yycheck[yyn] == YYERRCODE)
            {
            if (yydebug)
              debug("state "+state_peek(0)+", error recovery shifting to state "+yytable[yyn]+" ");
            yystate = yytable[yyn];
            state_push(yystate);
            val_push(yylval);
            doaction=false;
            break;
            }
          else
            {
            if (yydebug)
              debug("error recovery discarding state "+state_peek(0)+" ");
            if (stateptr<0)   //check for under & overflow here
              {
              yyerror("Stack underflow. aborting...");  //capital 'S'
              return 1;
              }
            state_pop();
            val_pop();
            }
          }
        }
      else            //discard this token
        {
        if (yychar == 0)
          return 1; //yyabort
        if (yydebug)
          {
          yys = null;
          if (yychar <= YYMAXTOKEN) yys = yyname[yychar];
          if (yys == null) yys = "illegal-symbol";
          debug("state "+yystate+", error recovery discards token "+yychar+" ("+yys+")");
          }
        yychar = -1;  //read another
        }
      }//end error recovery
    }//yyn=0 loop
    if (!doaction)   //any reason not to proceed?
      continue;      //skip action
    yym = yylen[yyn];          //get count of terminals on rhs
    if (yydebug)
      debug("state "+yystate+", reducing "+yym+" by rule "+yyn+" ("+yyrule[yyn]+")");
    if (yym>0)                 //if count of rhs not 'nil'
      yyval = val_peek(yym-1); //get current semantic value
    yyval = dup_yyval(yyval); //duplicate yyval if ParserVal is used as semantic value
    switch(yyn)
      {
//########## USER-SUPPLIED ACTIONS ##########
case 1:
//#line 32 "gramatica.y"
{
        NodoArbol nombre = gen.crearHojaAST((RegistroTS) val_peek(6).obj);
        NodoArbol decls = (NodoArbol) val_peek(4).obj;
        NodoArbol cuerpo = (NodoArbol) val_peek(2).obj;
        NodoArbol raiz = gen.crearNodoAST("PROGRAMA", nombre, decls);
        if (raiz != null){
          raiz.setTer(cuerpo);
        }
        gen.setRaizAST(raiz);
        yyval = new ParserVal(raiz);
      }
break;
case 4:
//#line 52 "gramatica.y"
{ yyval = new ParserVal(secuencia((NodoArbol) val_peek(1).obj, (NodoArbol) val_peek(0).obj)); }
break;
case 5:
//#line 54 "gramatica.y"
{ yyval = new ParserVal((Object) null); }
break;
case 10:
//#line 63 "gramatica.y"
{
        yyerrflag = 0;
        yyerror("Declaración inválida; se resincroniza en ';'.");
        yyval = new ParserVal((Object) null);
      }
break;
case 11:
//#line 71 "gramatica.y"
{ yyval = new ParserVal((Object) "USHORTINT"); }
break;
case 12:
//#line 72 "gramatica.y"
{ yyval = new ParserVal((Object) "DOUBLEF"); }
break;
case 13:
//#line 73 "gramatica.y"
{ yyval = new ParserVal((Object) ((RegistroTS) val_peek(0).obj).getLexema()); }
break;
case 14:
//#line 78 "gramatica.y"
{
        ArrayList<RegistroTS> lista = new ArrayList<>();
        lista.add((RegistroTS) val_peek(0).obj);
        yyval = new ParserVal(lista);
      }
break;
case 15:
//#line 84 "gramatica.y"
{
        @SuppressWarnings("unchecked")
        ArrayList<RegistroTS> lista = (ArrayList<RegistroTS>) val_peek(2).obj;
        lista.add((RegistroTS) val_peek(0).obj);
        yyval = val_peek(2);
      }
break;
case 16:
//#line 94 "gramatica.y"
{
        ArrayList<RegistroTS> regs = declararListaVariables((String) val_peek(2).obj,
                (List<RegistroTS>) val_peek(1).obj, lexico.getNroLinea(), "public");
        registrarEstructura("Declaración de variables");
        NodoArbol nodo = gen.crearNodoAST("VAR_DECL", null, null);
        nodo.setInfo(regs);
        yyval = new ParserVal(nodo);
      }
break;
case 17:
//#line 107 "gramatica.y"
{
        RegistroTS regID = (RegistroTS) val_peek(5).obj;
        String nombreTipo = regID.getLexema();
        String clave = nombreTipo + ":" + controlAmbitos.getAmbitoActual();
        if (ts.buscar(clave) != null) {
          errorSemantico("El tipo '" + nombreTipo + "' ya fue definido en el ámbito actual.");
          yyval = new ParserVal((Object) null);
        } else {
          List<RegistroTS> valores = (List<RegistroTS>) val_peek(2).obj;
          if (valores == null || valores.isEmpty()) {
            errorSemantico("La enumeración '" + nombreTipo + "' debe tener al menos un valor.");
          }
          String base = null;
          for (RegistroTS v : valores) {
            String baseValor = (v.getIdToken() == CTE_DOUBLEF) ? "DOUBLEF" : "USHORTINT";
            if (base != null && !base.equals(baseValor)) {
              errorSemantico("La enumeración '" + nombreTipo + "' mezcla valores ushortint y doublef.");
              break;
            }
            base = baseValor;
          }
          if (base == null) base = "USHORTINT";
          RegistroTS regTipo = ts.registrarTipoPersonalizado(clave, "type_name", valores);
          regTipo.setNroLinea(regID.getNroLinea());
          regTipo.setTipoBaseEnum(base);
          registrarEstructura("Enumeración (typedef)");
          NodoArbol nodo = gen.crearNodoAST("TYPEDEF", gen.crearHojaAST(regTipo), null);
          yyval = new ParserVal(nodo);
        }
      }
break;
case 18:
//#line 141 "gramatica.y"
{
        ArrayList<RegistroTS> lista = new ArrayList<>();
        lista.add((RegistroTS) val_peek(0).obj);
        yyval = new ParserVal(lista);
      }
break;
case 19:
//#line 147 "gramatica.y"
{
        ArrayList<RegistroTS> lista = (ArrayList<RegistroTS>) val_peek(2).obj;
        lista.add((RegistroTS) val_peek(0).obj);
        yyval = val_peek(2);
      }
break;
case 20:
//#line 156 "gramatica.y"
{
        NodoArbol n = (NodoArbol) val_peek(0).obj;
        yyval = new ParserVal(n.getRegTS());
      }
break;
case 21:
//#line 161 "gramatica.y"
{
        aplicarSignoNegativo(val_peek(0));
        NodoArbol n = (NodoArbol) val_peek(0).obj;
        yyval = new ParserVal(n.getRegTS());
      }
break;
case 22:
//#line 171 "gramatica.y"
{
        InfoFuncion info = (InfoFuncion) val_peek(5).obj;
        NodoArbol decls = (NodoArbol) val_peek(4).obj;
        NodoArbol cuerpo = (NodoArbol) val_peek(2).obj;
        yyval = new ParserVal(cerrarFuncion(info, decls, cuerpo));
      }
break;
case 23:
//#line 181 "gramatica.y"
{
        yyval = new ParserVal(abrirFuncion((String) val_peek(5).obj, (RegistroTS) val_peek(3).obj,
                (List<ParametroFormal>) val_peek(1).obj, "nombre_funcion", "public"));
      }
break;
case 24:
//#line 186 "gramatica.y"
{
        yyerrflag = 0;
        yyerror("Parámetros formales inválidos en la función; se resincroniza al cerrar paréntesis.");
        yyval = new ParserVal(abrirFuncion((String) val_peek(5).obj, (RegistroTS) val_peek(3).obj, new ArrayList<>(), "nombre_funcion", "public"));
      }
break;
case 25:
//#line 195 "gramatica.y"
{
        ArrayList<ParametroFormal> lista = new ArrayList<>();
        lista.add(new ParametroFormal(((RegistroTS) val_peek(0).obj).getLexema(), (String) val_peek(1).obj));
        yyval = new ParserVal(lista);
      }
break;
case 26:
//#line 201 "gramatica.y"
{
        ArrayList<ParametroFormal> lista = (ArrayList<ParametroFormal>) val_peek(3).obj;
        lista.add(new ParametroFormal(((RegistroTS) val_peek(0).obj).getLexema(), (String) val_peek(1).obj));
        yyval = val_peek(3);
      }
break;
case 27:
//#line 212 "gramatica.y"
{
        RegistroTS regClase = (RegistroTS) val_peek(1).obj;
        controlAmbitos.cerrarAmbito();
        if (!pilaClases.isEmpty()) pilaClases.pop();
        if (!pilaAmbitosClase.isEmpty()) pilaAmbitosClase.pop();
        NodoArbol metodos = null;
        for (NodoArbol m : regClase.getMetodos()) {
          metodos = secuencia(metodos, m);
        }
        NodoArbol nodo = gen.crearNodoAST("CLASS", gen.crearHojaAST(regClase), metodos);
        yyval = new ParserVal(nodo);
      }
break;
case 28:
//#line 228 "gramatica.y"
{
        String nombre = ((RegistroTS) val_peek(0).obj).getLexema();
        String clave = nombre + ":" + controlAmbitos.getAmbitoActual();
        RegistroTS regClase = ts.buscar(clave);
        if (regClase != null && "nombre_clase".equalsIgnoreCase(regClase.getUso())) {
          errorSemantico("La clase '" + nombre + "' ya fue declarada en el ámbito actual.");
        } else {
          regClase = ts.registrarClase(clave, "nombre_clase");
          regClase.setNroLinea(((RegistroTS) val_peek(0).obj).getNroLinea());
        }
        pilaClases.push(regClase);
        controlAmbitos.abrirAmbito(nombre);
        pilaAmbitosClase.push(controlAmbitos.getAmbitoActual());
        yyval = new ParserVal(regClase);
      }
break;
case 32:
//#line 256 "gramatica.y"
{
        declararListaVariables((String) val_peek(2).obj, (List<RegistroTS>) val_peek(1).obj, lexico.getNroLinea(), "public");
        registrarEstructura("Atributo de clase");
      }
break;
case 33:
//#line 261 "gramatica.y"
{
        declararListaVariables((String) val_peek(2).obj, (List<RegistroTS>) val_peek(1).obj, lexico.getNroLinea(), "private");
        registrarEstructura("Atributo privado de clase");
      }
break;
case 34:
//#line 266 "gramatica.y"
{
        InfoFuncion info = (InfoFuncion) val_peek(5).obj;
        cerrarFuncion(info, (NodoArbol) val_peek(4).obj, (NodoArbol) val_peek(2).obj);
        registrarEstructura("Método de clase");
      }
break;
case 35:
//#line 272 "gramatica.y"
{
        registrarAmigo(((RegistroTS) val_peek(1).obj).getLexema());
        registrarEstructura("Declaración friend");
      }
break;
case 36:
//#line 277 "gramatica.y"
{
        procesarHerencia((List<RegistroTS>) val_peek(1).obj);
        registrarEstructura("Herencia");
      }
break;
case 37:
//#line 282 "gramatica.y"
{
        yyerrflag = 0;
        yyerror("Miembro de clase inválido; se resincroniza en ';'.");
      }
break;
case 38:
//#line 290 "gramatica.y"
{
        yyval = new ParserVal(abrirFuncion((String) val_peek(5).obj, (RegistroTS) val_peek(3).obj,
                (List<ParametroFormal>) val_peek(1).obj, "metodo", "public"));
      }
break;
case 39:
//#line 295 "gramatica.y"
{
        yyval = new ParserVal(abrirFuncion((String) val_peek(5).obj, (RegistroTS) val_peek(3).obj,
                (List<ParametroFormal>) val_peek(1).obj, "metodo", "private"));
      }
break;
case 40:
//#line 300 "gramatica.y"
{
        yyval = new ParserVal(abrirFuncion((String) val_peek(4).obj, (RegistroTS) val_peek(3).obj,
                (List<ParametroFormal>) val_peek(1).obj, "metodo", "public"));
      }
break;
case 41:
//#line 305 "gramatica.y"
{
        yyval = new ParserVal(abrirFuncion((String) val_peek(4).obj, (RegistroTS) val_peek(3).obj,
                (List<ParametroFormal>) val_peek(1).obj, "metodo", "private"));
      }
break;
case 42:
//#line 315 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 43:
//#line 317 "gramatica.y"
{
        yyval = val_peek(2);
        registrarEstructura("Bloque compuesto");
      }
break;
case 44:
//#line 325 "gramatica.y"
{ yyval = new ParserVal(secuencia((NodoArbol) val_peek(1).obj, (NodoArbol) val_peek(0).obj)); }
break;
case 45:
//#line 327 "gramatica.y"
{ yyval = new ParserVal((Object) null); }
break;
case 47:
//#line 333 "gramatica.y"
{ yyval = val_peek(1); }
break;
case 51:
//#line 338 "gramatica.y"
{
        yyerrflag = 0;
        yyerror("Sentencia inválida; se resincroniza en ';'.");
        yyval = new ParserVal((Object) null);
      }
break;
case 52:
//#line 347 "gramatica.y"
{
        RegistroTS reg = buscarVariableVisibilidad(((RegistroTS) val_peek(3).obj).getLexema());
        if (reg == null) {
          errorSemantico("La variable '" + ((RegistroTS) val_peek(3).obj).getLexema() + "' no está declarada o no es visible.");
          yyval = new ParserVal((Object) null);
        } else if (!ts.esAsignable(reg)) {
          errorSemantico("El símbolo '" + reg.getNombreSimple() + "' no es asignable (uso: " + reg.getUso() + ").");
          yyval = new ParserVal((Object) null);
        } else {
          NodoArbol nodo = gen.verificarAsignacion(gen.crearHojaAST(reg), (NodoArbol) val_peek(1).obj, lexico.getNroLinea());
          registrarEstructura("Asignación");
          yyval = new ParserVal(nodo);
        }
      }
break;
case 53:
//#line 362 "gramatica.y"
{
        String nombreObjeto = ((RegistroTS) val_peek(6).obj).getLexema();
        RegistroTS regObjeto = buscarVariableVisibilidad(nombreObjeto);
        if (regObjeto == null) {
          errorSemantico("El objeto '" + nombreObjeto + "' no está declarado o no es visible.");
          yyval = new ParserVal((Object) null);
        } else if (!gen.esTipoObjeto(regObjeto.getTipoToken(), regObjeto.getAmbito())) {
          errorSemantico("El identificador '" + nombreObjeto + "' no es un objeto con acceso posicional.");
          yyval = new ParserVal((Object) null);
        } else {
          NodoArbol indice = (NodoArbol) val_peek(4).obj;
          NodoArbol expr = (NodoArbol) val_peek(1).obj;
          boolean permitido = verificarPermisoPosicional(regObjeto, indice);
          if (!permitido) {
            errorSemantico("Acceso denegado a un atributo privado de la clase '" + regObjeto.getTipoToken() + "'.");
            yyval = new ParserVal((Object) null);
          } else {
            NodoArbol nodo = gen.verificarEscrituraAtributo(regObjeto, indice, expr, lexico.getNroLinea());
            registrarEstructura("Asignación a atributo posicional");
            yyval = new ParserVal(nodo);
          }
        }
      }
break;
case 54:
//#line 389 "gramatica.y"
{
        NodoArbol cond = gen.crearNodoAST("cond", (NodoArbol) val_peek(5).obj, null);
        NodoArbol cuerpo = gen.crearNodoAST("cuerpo", (NodoArbol) val_peek(3).obj, (NodoArbol) val_peek(2).obj);
        NodoArbol nodo = gen.crearNodoAST("IF", cond, cuerpo);
        registrarEstructura("Sentencia IF");
        yyval = new ParserVal(nodo);
      }
break;
case 55:
//#line 397 "gramatica.y"
{
            yyerrflag = 0;
            yyerror("Falta 'end_if;' al finalizar la sentencia IF-ELSE.");
            NodoArbol cond = gen.crearNodoAST("cond", (NodoArbol) val_peek(5).obj, null);
            NodoArbol cuerpo = gen.crearNodoAST("cuerpo", (NodoArbol) val_peek(3).obj, (NodoArbol) val_peek(1).obj);
            NodoArbol nodo = gen.crearNodoAST("IF", cond, cuerpo);
            yyval = new ParserVal(nodo);
        }
break;
case 56:
//#line 409 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 57:
//#line 411 "gramatica.y"
{ yyval = new ParserVal((Object) null); }
break;
case 58:
//#line 415 "gramatica.y"
{ 
        NodoArbol cond = gen.crearNodoAST("cond", (NodoArbol) val_peek(3).obj, null); 
        NodoArbol cuerpo = gen.crearNodoAST("cuerpo", (NodoArbol) val_peek(0).obj, null); 
        NodoArbol nodo = gen.crearNodoAST("WHILE", cond, cuerpo); 
        registrarEstructura("Sentencia WHILE-REPEAT"); 
        yyval = new ParserVal(nodo); 
    }
break;
case 59:
//#line 423 "gramatica.y"
{
            yyerror("Falta la palabra reservada 'repeat' en la sentencia WHILE.");
        }
break;
case 60:
//#line 427 "gramatica.y"
{
            NodoArbol cond = gen.crearNodoAST("cond", (NodoArbol) val_peek(3).obj, null);
            NodoArbol cuerpo = gen.crearNodoAST("cuerpo", (NodoArbol) val_peek(0).obj, null);
            NodoArbol nodo = gen.crearNodoAST("WHILE", cond, cuerpo);
            yyval = new ParserVal(nodo);
        }
break;
case 61:
//#line 434 "gramatica.y"
{ 
        yyerrflag = 0; /* Reinicia la bandera interna de error en BYACC/J (equivalente a yyerrok en Java) */
        yyerror("[RECUPERACIÓN] Error sintáctico en la condición del WHILE; resincronizado en REPEAT."); 
        NodoArbol cond = gen.crearNodoAST("cond", null, null); 
        NodoArbol cuerpo = gen.crearNodoAST("cuerpo", (NodoArbol) val_peek(0).obj, null); 
        NodoArbol nodo = gen.crearNodoAST("WHILE", cond, cuerpo); 
        yyval = new ParserVal(nodo); 
      }
break;
case 62:
//#line 446 "gramatica.y"
{
        if (pilaTiposRetorno.isEmpty()) {
          errorSemantico("Sentencia 'ret' fuera de una función.");
          yyval = new ParserVal((Object) null);
        } else {
          String tipoFuncion = pilaTiposRetorno.peek();
          NodoArbol expr = (NodoArbol) val_peek(2).obj;
          NodoArbol nodo = crearRetorno(expr, tipoFuncion);
          registrarEstructura("Sentencia RET");
          yyval = new ParserVal(nodo);
        }
      }
break;
case 63:
//#line 462 "gramatica.y"
{
        NodoArbol hoja = gen.crearHojaAST((RegistroTS) val_peek(1).obj);
        NodoArbol nodo = gen.crearNodoAST("POUT", hoja, null);
        registrarEstructura("Sentencia POUT (cadena)");
        yyval = new ParserVal(nodo);
      }
break;
case 64:
//#line 469 "gramatica.y"
{
        NodoArbol nodo = gen.crearNodoAST("POUT", (NodoArbol) val_peek(1).obj, null);
        registrarEstructura("Sentencia POUT (expresión)");
        yyval = new ParserVal(nodo);
      }
break;
case 65:
//#line 475 "gramatica.y"
{
          yyerror("Falta argumento en sentencia POUT.");
          yyval = new ParserVal((Object) null);
      }
break;
case 66:
//#line 485 "gramatica.y"
{
        NodoArbol nodo = gen.verificarYConvertirTipos((String) val_peek(1).obj,
                (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea());
        yyval = new ParserVal(nodo);
      }
break;
case 67:
//#line 493 "gramatica.y"
{ yyval = new ParserVal((Object) "=="); }
break;
case 68:
//#line 494 "gramatica.y"
{ yyval = new ParserVal((Object) "!="); }
break;
case 69:
//#line 495 "gramatica.y"
{ yyval = new ParserVal((Object) ">="); }
break;
case 70:
//#line 496 "gramatica.y"
{ yyval = new ParserVal((Object) "<="); }
break;
case 71:
//#line 497 "gramatica.y"
{ yyval = new ParserVal((Object) ">"); }
break;
case 72:
//#line 498 "gramatica.y"
{ yyval = new ParserVal((Object) "<"); }
break;
case 73:
//#line 503 "gramatica.y"
{ yyval = new ParserVal(gen.verificarYConvertirTipos("+", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea())); }
break;
case 74:
//#line 505 "gramatica.y"
{ yyval = new ParserVal(gen.verificarYConvertirTipos("-", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea())); }
break;
case 75:
//#line 507 "gramatica.y"
{ yyval = new ParserVal(gen.verificarYConvertirTipos("*", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea())); }
break;
case 76:
//#line 509 "gramatica.y"
{ yyval = new ParserVal(gen.verificarYConvertirTipos("/", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea())); }
break;
case 77:
//#line 511 "gramatica.y"
{
        NodoArbol expr = (NodoArbol) val_peek(0).obj;
        if (expr != null && expr.getRegTS() != null) {
          aplicarSignoNegativo(val_peek(0));
          yyval = val_peek(0);
        } else {
          NodoArbol nodo = gen.crearNodoAST("UMINUS", expr, null);
          if (expr != null) nodo.setTipoToken(expr.getTipoToken());
          yyval = new ParserVal(nodo);
        }
      }
break;
case 78:
//#line 523 "gramatica.y"
{ yyval = val_peek(1); }
break;
case 79:
//#line 525 "gramatica.y"
{
        RegistroTS reg = buscarVariableVisibilidad(((RegistroTS) val_peek(2).obj).getLexema());
        if (reg == null) {
          errorSemantico("Variable '" + ((RegistroTS) val_peek(2).obj).getLexema() + "' no declarada en asignación interna.");
          yyval = new ParserVal((Object) null);
        } else if (!ts.esAsignable(reg)) {
          errorSemantico("El símbolo '" + reg.getNombreSimple() + "' no es asignable en una expresión.");
          yyval = new ParserVal((Object) null);
        } else {
          NodoArbol nodo = gen.verificarAsignacionEnExpresion(gen.crearHojaAST(reg), (NodoArbol) val_peek(0).obj, lexico.getNroLinea());
          registrarEstructura("Asignación interna (Tema 18)");
          yyval = new ParserVal(nodo);
        }
      }
break;
case 80:
//#line 540 "gramatica.y"
{
        RegistroTS regFunc = buscarFuncionVisible(((RegistroTS) val_peek(4).obj).getLexema());
        if (regFunc == null) {
          errorSemantico("La función '" + ((RegistroTS) val_peek(4).obj).getLexema() + "' no está declarada o no es visible.");
          yyval = new ParserVal((Object) null);
        } else {
          NodoArbol nodo = gen.crearInvocacion(regFunc, (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea());
          registrarEstructura("Invocación de función");
          yyval = new ParserVal(nodo);
        }
      }
break;
case 81:
//#line 552 "gramatica.y"
{
        if (val_peek(6).obj == null || val_peek(4).obj == null) {
          yyval = new ParserVal((Object) null);
        } else {
          String nombreObjeto = ((RegistroTS) val_peek(6).obj).getLexema();
          String nombreMetodo = ((RegistroTS) val_peek(4).obj).getLexema();
          RegistroTS regObjeto = buscarVariableVisibilidad(nombreObjeto);
          if (regObjeto == null || !gen.esTipoObjeto(regObjeto.getTipoToken(), regObjeto.getAmbito())) {
            errorSemantico("El objeto '" + nombreObjeto + "' no está declarado o no es de un tipo con métodos.");
            yyval = new ParserVal((Object) null);
          } else {
            String tipoClase = regObjeto.getTipoToken();
            RegistroTS regMetodo = ts.buscarMetodoEnHerencia(tipoClase, nombreMetodo);
            if (regMetodo == null) {
              errorSemantico("El método '" + nombreMetodo + "' no existe en la clase '" + tipoClase + "' ni en su herencia.");
              yyval = new ParserVal((Object) null);
            } else {
              RegistroTS regClase = ts.buscar(tipoClase + ":main");
              if (regClase != null && !ts.tienePermisoAcceso(regClase, regMetodo, controlAmbitos.getAmbitoActual())) {
                errorSemantico("Acceso denegado: el método '" + nombreMetodo + "' es privado en '" + tipoClase + "'.");
                yyval = new ParserVal((Object) null);
              } else {
                NodoArbol nodo = gen.crearInvocacion(regMetodo, (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea());
                if (nodo != null){
                  nodo.setTer(gen.crearHojaAST(regObjeto));
                }
                registrarEstructura("Invocación de método");
                yyval = new ParserVal(nodo);
              }
            }
          }
        }
      }
break;
case 82:
//#line 586 "gramatica.y"
{
        String nombreObjeto = ((RegistroTS) val_peek(3).obj).getLexema();
        RegistroTS regObjeto = buscarVariableVisibilidad(nombreObjeto);
        if (regObjeto == null || !gen.esTipoObjeto(regObjeto.getTipoToken(), regObjeto.getAmbito())) {
          errorSemantico("El objeto '" + nombreObjeto + "' no admite acceso posicional.");
          yyval = new ParserVal((Object) null);
        } else {
          boolean permitido = verificarPermisoPosicional(regObjeto, (NodoArbol) val_peek(1).obj);
          if (!permitido) {
            errorSemantico("Acceso denegado a un atributo privado de la clase '" + regObjeto.getTipoToken() + "'.");
            yyval = new ParserVal((Object) null);
          } else {
            NodoArbol nodo = gen.verificarLecturaAtributo(regObjeto, (NodoArbol) val_peek(1).obj, lexico.getNroLinea());
            registrarEstructura("Lectura de atributo posicional");
            yyval = new ParserVal(nodo);
          }
        }
      }
break;
case 83:
//#line 605 "gramatica.y"
{
        String lexemaVar = ((RegistroTS) val_peek(0).obj).getLexema();
        RegistroTS reg = buscarVariableVisibilidad(lexemaVar);
        if (reg == null) {
          errorSemantico("La variable '" + lexemaVar + "' no está declarada o no es visible.");
          yyval = new ParserVal((Object) null);
        } else if ("nombre_clase".equalsIgnoreCase(reg.getUso())
                || "nombre_funcion".equalsIgnoreCase(reg.getUso())
                || "metodo".equalsIgnoreCase(reg.getUso())
                || "type_name".equalsIgnoreCase(reg.getUso())) {
          errorSemantico("El identificador '" + lexemaVar + "' no puede usarse como variable.");
          yyval = new ParserVal((Object) null);
        } else {
          yyval = new ParserVal(gen.crearHojaAST(reg));
        }
      }
break;
case 84:
//#line 622 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 85:
//#line 627 "gramatica.y"
{
        RegistroTS reg = buscarVariableVisibilidad(((RegistroTS) val_peek(0).obj).getLexema());
        if (reg == null) {
          errorSemantico("Variable '" + ((RegistroTS) val_peek(0).obj).getLexema() + "' no declarada.");
          yyval = new ParserVal((Object) null);
        } else {
          yyval = new ParserVal(gen.crearHojaAST(reg));
        }
      }
break;
case 86:
//#line 637 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 87:
//#line 639 "gramatica.y"
{
        aplicarSignoNegativo(val_peek(0));
        yyval = val_peek(0);
      }
break;
case 88:
//#line 647 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 89:
//#line 649 "gramatica.y"
{
        NodoArbol nodo = gen.crearNodoAST(",", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj);
        yyval = new ParserVal(nodo);
      }
break;
case 90:
//#line 657 "gramatica.y"
{ yyval = val_peek(1); }
break;
case 91:
//#line 659 "gramatica.y"
{ yyval = new ParserVal((Object) null); }
break;
case 92:
//#line 664 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 93:
//#line 666 "gramatica.y"
{
        NodoArbol nodo = gen.crearNodoAST(",", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj);
        yyval = new ParserVal(nodo);
      }
break;
case 94:
//#line 674 "gramatica.y"
{ yyval = new ParserVal(gen.crearHojaAST((RegistroTS) val_peek(0).obj)); }
break;
case 95:
//#line 676 "gramatica.y"
{
        validarConstanteDoublef(val_peek(0));
        yyval = new ParserVal(gen.crearHojaAST((RegistroTS) val_peek(0).obj));
      }
break;
//#line 1675 "Parser.java"
//########## END OF USER-SUPPLIED ACTIONS ##########
    }//switch
    //#### Now let's reduce... ####
    if (yydebug) debug("reduce");
    state_drop(yym);             //we just reduced yylen states
    yystate = state_peek(0);     //get new state
    val_drop(yym);               //corresponding value drop
    yym = yylhs[yyn];            //select next TERMINAL(on lhs)
    if (yystate == 0 && yym == 0)//done? 'rest' state and at first TERMINAL
      {
      if (yydebug) debug("After reduction, shifting from state 0 to state "+YYFINAL+"");
      yystate = YYFINAL;         //explicitly say we're done
      state_push(YYFINAL);       //and save it
      val_push(yyval);           //also save the semantic value of parsing
      if (yychar < 0)            //we want another character?
        {
        yychar = yylex();        //get next character
        if (yychar<0) yychar=0;  //clean, if necessary
        if (yydebug)
          yylexdebug(yystate,yychar);
        }
      if (yychar == 0)          //Good exit (if lex returns 0 ;-)
         break;                 //quit the loop--all DONE
      }//if yystate
    else                        //else not done yet
      {                         //get next state and push, for next yydefred[]
      yyn = yygindex[yym];      //find out where to go
      if ((yyn != 0) && (yyn += yystate) >= 0 &&
            yyn <= YYTABLESIZE && yycheck[yyn] == yystate)
        yystate = yytable[yyn]; //get new state
      else
        yystate = yydgoto[yym]; //else go to new defred
      if (yydebug) debug("after reduction, shifting from state "+state_peek(0)+" to state "+yystate+"");
      state_push(yystate);     //going again, so push state & val...
      val_push(yyval);         //for next action
      }
    }//main loop
  return 0;//yyaccept!!
}
//## end of method parse() ######################################



//## run() --- for Thread #######################################
/**
 * A default run method, used for operating this parser
 * object in the background.  It is intended for extending Thread
 * or implementing Runnable.  Turn off with -Jnorun .
 */
public void run()
{
  yyparse();
}
//## end of method run() ########################################



//## Constructors ###############################################
/**
 * Default constructor.  Turn off with -Jnoconstruct .

 */
public Parser()
{
  //nothing to do
}


/**
 * Create a parser, setting the debug to true or false.
 * @param debugMe true for debugging, false for no debug.
 */
public Parser(boolean debugMe)
{
  yydebug=debugMe;
}
//###############################################################



}
//################### END OF CLASS ##############################
