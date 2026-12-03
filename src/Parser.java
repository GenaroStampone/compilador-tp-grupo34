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
    3,    0,    1,    1,    2,    2,    5,    5,    5,    5,
    5,   10,   10,   10,   11,   11,    6,    7,   12,   12,
   13,   13,    9,   15,   15,   16,   16,    8,   17,   18,
   19,   19,   20,   20,   20,   20,   20,   20,   21,   21,
   21,   21,   22,   22,    4,    4,   23,   23,   23,   23,
   23,   23,   24,   24,   26,   26,   31,   31,   27,   32,
   27,   27,   28,   25,   25,   25,   30,   33,   33,   33,
   33,   33,   33,   29,   29,   29,   29,   29,   29,   29,
   29,   29,   29,   29,   29,   34,   34,   34,   35,   35,
   36,   36,   37,   37,   14,   14,
};
final static short yylen[] = {                            2,
    0,    8,    1,    0,    2,    0,    1,    1,    1,    1,
    2,    1,    1,    1,    1,    3,    3,    7,    1,    3,
    1,    2,    6,    6,    6,    2,    4,    2,    2,    4,
    2,    0,    3,    4,    6,    3,    3,    2,    6,    7,
    5,    6,    1,    4,    2,    0,    1,    2,    1,    1,
    1,    2,    4,    7,    8,    7,    2,    0,    6,    0,
    6,    4,    5,    4,    4,    3,    3,    1,    1,    1,
    1,    1,    1,    3,    3,    3,    3,    2,    3,    3,
    5,    7,    4,    1,    1,    1,    1,    2,    1,    3,
    3,    0,    1,    3,    1,    1,
};
final static short yydefred[] = {                         0,
    0,    0,    3,    6,    0,    0,   14,    0,    0,   12,
   13,    0,    5,    7,    8,    9,   10,    0,    6,    0,
   11,    0,   29,   46,   15,    0,    0,    0,   32,   28,
    0,    0,    0,   17,    0,   46,    0,    0,    0,    0,
    0,    0,    0,    0,    0,   45,   47,    0,   49,   50,
   51,    0,   16,    0,    0,    0,    0,    0,    0,    0,
   31,    6,   95,   96,    0,    0,   19,   21,   52,    0,
    0,    0,    2,    0,    0,    0,    0,   48,    0,    0,
    0,    0,   38,   30,    0,    0,    0,    0,    0,    0,
    0,   22,    0,    0,    0,    0,    0,   85,    0,    0,
    0,    0,    0,   66,    0,    0,    0,    0,   25,   26,
    0,   24,   23,    0,    0,    0,   36,   37,    0,    0,
   33,   46,   18,   20,    0,    0,    0,    0,   78,    0,
    0,    0,    0,    0,   53,    0,   68,   69,   70,   71,
   72,   73,    0,    0,   64,   65,   46,   62,   43,    0,
    0,    0,    0,    0,   34,    0,    0,    0,    0,   86,
    0,   87,   80,    0,    0,    0,   79,    0,    0,   76,
   77,    0,    0,    0,    0,    0,    0,   63,   27,    0,
    0,   41,    0,    0,   83,   88,    0,    0,    0,    0,
    0,    0,    0,   59,   61,   42,    0,   39,   35,    0,
    0,   81,    0,   54,   57,   56,    0,   44,   40,   93,
    0,    0,   55,   91,    0,   82,   94,
};
final static short yydgoto[] = {                          2,
    4,    5,   12,   32,   13,   14,   15,   16,   17,   80,
   27,   66,   67,   98,   19,   81,   20,   30,   37,   61,
   62,  148,  149,   47,   48,   49,   50,   51,  101,  102,
  192,  177,  143,  163,  165,  202,  211,
};
final static short yysindex[] = {                      -192,
   25,    0,    0,    0,  -91,   27,    0, -141, -139,    0,
    0, -119,    0,    0,    0,    0,    0, -204,    0, -117,
    0,   88,    0,    0,    0,  -90,   34, -150,    0,    0,
 -108,  -62,  143,    0,  -66,    0, -174,   15,  130, -161,
  161,  153,  178,  -35,  184,    0,    0,  181,    0,    0,
    0, -145,    0,  -59,  212,  229, -152,   35,   42, -186,
    0,    0,    0,    0,   19,  -30,    0,    0,    0,  -28,
  -28,  -28,    0,   23,  -17,  -28,  -28,    0,  259,   44,
  136,  252,    0,    0, -136,  258,  125,  281,   71,  137,
 -116,    0,  271,   15,   -6,  -28,  -28,    0,  109,  -10,
    7,  294,  296,    0,  277,  -47,  298,  284,    0,    0,
 -152,    0,    0,  300,   84,  156,    0,    0, -152,  302,
    0,    0,    0,    0,  -28,   -3,  -28,   86,    0,  291,
  -28,  -28,  -28,  -28,    0,   66,    0,    0,    0,    0,
    0,    0,  -28,  -47,    0,    0,    0,    0,    0,   77,
  287,   90, -152,  308,    0,  191, -152,   28,   14,    0,
   19,    0,    0,  180,  192,  309,    0,   45,   45,    0,
    0,  -28,  180,   89,   41,  -47,  -47,    0,    0,  193,
 -152,    0,  203,  293,    0,    0,  -28,   69,  -28,  129,
  -47, -148,  295,    0,    0,    0,  216,    0,    0,  180,
   19,    0,  223,    0,    0,    0,  297,    0,    0,    0,
  -29,   69,    0,    0,   19,    0,    0,
};
final static short yyrindex[] = {                         0,
 -114,    0,    0,    0,   91,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  167,    0,    0,
    0,    0,    0,    0,  -41,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  167,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,   48,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,    0,    0,  235,    0,    0,    0,  -21,  -14,    0,
    0,    0,  312, -134,    0,    0,    0,    0,    0,    0,
    0,    0,    0,    0,    0,    0,    0,  -34,    0,    0,
    0,    0,    0,    0,    0,    0,    0,    0,    0,  269,
    0,    0,    0,    0,    0,    0,    0,    0,    0,    0,
    0,  -34,    0,    0,    0,    0,    0,
};
final static short yygindex[] = {                         0,
    0,   17,    0,   11,    0,    0,    0,    0,    0,   53,
   16,    0,  263,  -22,    0,  -68,    0,    0,    0,    0,
    0,  -82,   12,    0,    0,    0,    0,    0,    3,  282,
    0,    0,    0,    0,  170,  148,    0,
};
final static int YYTABLESIZE=360;
static short yytable[];
static { yytable();}
static void yytable(){
yytable = new short[]{                         84,
   84,   84,   84,   84,   76,   84,   92,   92,   92,   92,
   92,   97,   92,   94,  215,   68,   96,   84,   84,   74,
   84,   74,   74,   74,   92,   92,   75,   92,   75,   75,
   75,  133,  131,  127,  132,   28,  134,   74,   74,  128,
   74,  161,   92,   46,   75,   75,   54,   75,  133,  131,
  156,  132,   25,  134,  126,  133,  131,   18,  132,   65,
  134,  174,   97,  104,    1,   46,  142,   96,  141,   26,
   88,   68,   99,  100,   87,   90,  105,   35,   91,  108,
   18,   55,    7,    3,  180,   21,  133,   89,  183,   60,
   56,  134,   34,  194,  195,   57,   58,   59,  129,  130,
  116,   10,   11,  162,    7,    6,    7,  206,  205,   85,
   79,    7,  197,   36,  207,   22,   70,   23,    8,   71,
  114,   58,    9,   10,   11,   10,   11,  159,   58,  164,
   10,   11,  158,  168,  169,  170,  171,  115,  186,    6,
    7,    4,    4,   18,   24,  173,   29,  122,   31,    4,
  133,  131,    8,  132,    4,  134,    9,  175,    4,   10,
   11,    4,    4,  152,    6,    7,   33,  135,   35,   46,
  133,  131,   38,  132,  190,  134,  112,    8,  210,  111,
   35,    9,   52,  118,   10,   11,   46,  204,   69,  200,
   53,  164,  217,   39,   40,  121,   39,   40,   41,   35,
   72,   41,   42,   43,   44,   82,   43,   44,   39,   40,
   15,   73,   45,   41,  155,   45,  147,   74,   43,   44,
   75,  133,  131,   77,  132,   15,  134,   45,   95,   63,
   64,  182,  188,  196,  111,  187,  111,   84,   84,   78,
   84,   84,   84,  198,   92,   92,  111,   92,   92,   92,
  106,   93,  214,  160,   63,   64,  209,   74,   74,  111,
   74,   74,   74,  212,   75,   75,  187,   75,   75,   75,
   83,  136,   63,   64,  125,   89,   63,   64,   89,   95,
   63,   64,  103,   39,   40,  137,  138,   84,   41,  139,
  140,   86,  184,   43,   44,  185,   39,   40,   25,  109,
  110,   41,   45,   60,   60,  193,   43,   44,   60,   90,
  113,   60,   90,   60,   60,   45,  117,  146,  133,  131,
  119,  132,   60,  134,  151,  133,  131,  120,  132,  123,
  134,  167,  133,  131,  144,  132,  145,  134,  150,  153,
  154,  157,  166,  172,  176,  178,  179,  181,  189,  201,
  191,  199,   67,  208,    1,  213,  124,  107,  203,  216,
};
}
static short yycheck[];
static { yycheck(); }
static void yycheck() {
yycheck = new short[] {                         41,
   42,   43,   44,   45,   40,   47,   41,   42,   43,   44,
   45,   40,   47,   44,   44,   38,   45,   59,   60,   41,
   62,   43,   44,   45,   59,   60,   41,   62,   43,   44,
   45,   42,   43,   40,   45,   19,   47,   59,   60,   46,
   62,   45,   65,   32,   59,   60,   36,   62,   42,   43,
  119,   45,  257,   47,   61,   42,   43,    5,   45,   45,
   47,  144,   40,   41,  257,   54,   60,   45,   62,  274,
  257,   94,   70,   71,   59,   60,   74,   44,   62,   77,
   28,  256,  257,   59,  153,   59,   42,  274,  157,   37,
  265,   47,   59,  176,  177,  270,  271,  272,   96,   97,
   85,  276,  277,  126,  257,  256,  257,  256,  191,   57,
  256,  257,  181,  264,  263,  257,  278,  257,  269,  281,
  257,  256,  273,  276,  277,  276,  277,  125,  263,  127,
  276,  277,  122,  131,  132,  133,  134,  274,  161,  256,
  257,  256,  257,   91,  264,  143,  264,  264,   61,  264,
   42,   43,  269,   45,  269,   47,  273,  147,  273,  276,
  277,  276,  277,  111,  256,  257,  257,   59,   44,  158,
   42,   43,  281,   45,  172,   47,   41,  269,  201,   44,
   44,  273,   40,   59,  276,  277,  175,   59,   59,  187,
  257,  189,  215,  256,  257,   59,  256,  257,  261,   44,
   40,  261,  265,  266,  267,  265,  266,  267,  256,  257,
   44,   59,  275,  261,   59,  275,  264,   40,  266,  267,
  256,   42,   43,   40,   45,   59,   47,  275,  257,  258,
  259,   41,   41,   41,   44,   44,   44,  279,  280,   59,
  282,  283,  284,   41,  279,  280,   44,  282,  283,  284,
  268,  282,  282,  257,  258,  259,   41,  279,  280,   44,
  282,  283,  284,   41,  279,  280,   44,  282,  283,  284,
   59,  282,  258,  259,  281,   41,  258,  259,   44,  257,
  258,  259,  260,  256,  257,  279,  280,   59,  261,  283,
  284,  257,  265,  266,  267,  282,  256,  257,  257,   41,
  257,  261,  275,  256,  257,  265,  266,  267,  261,   41,
   59,  264,   44,  266,  267,  275,   59,   41,   42,   43,
   40,   45,  275,   47,   41,   42,   43,  257,   45,   59,
   47,   41,   42,   43,   41,   45,   41,   47,   41,   40,
  257,   40,  257,  278,  268,   59,  257,   40,   40,  281,
  262,   59,   41,   59,  264,   59,   94,   76,  189,  212,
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
"$$1 :",
"programa : ID fin_cabecera bloque_declarativo $$1 BEGIN lista_sentencias END ';'",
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
"sentencia_if : IF '(' condicion ')' bloque_compuesto rama_else error",
"rama_else : ELSE bloque_compuesto",
"rama_else :",
"sentencia_while : WHILE '(' condicion ')' REPEAT bloque_compuesto",
"$$2 :",
"sentencia_while : WHILE '(' condicion ')' $$2 bloque_compuesto",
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

//#line 687 "gramatica.y"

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

private static class AmigoPendiente {
    final RegistroTS claseDuena;
    final String nombreAmigo;
    final int linea;

    AmigoPendiente(RegistroTS claseDuena, String nombreAmigo, int linea) {
        this.claseDuena = claseDuena;
        this.nombreAmigo = nombreAmigo;
        this.linea = linea;
    }
}

private final List<AmigoPendiente> amigosPendientes = new ArrayList<>();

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

    // Si ya fue declarado antes, validamos su uso ahora mismo
    if (regAmigo != null && regAmigo.getUso() != null) {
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
        return;
    }

    // Si todavía no existe, habilitamos el permiso y diferimos la validación
    pilaClases.peek().agregarAmigo(nombreAmigo);
    amigosPendientes.add(new AmigoPendiente(pilaClases.peek(), nombreAmigo, lexico.getNroLinea()));
}

private void validarAmigosPendientes() {
    for (AmigoPendiente ap : amigosPendientes) {
        RegistroTS regAmigo = ts.buscar(ap.nombreAmigo + ":main");
        if (regAmigo == null) {
            regAmigo = ts.buscar(ap.nombreAmigo);
        }

        if (regAmigo == null || regAmigo.getUso() == null) {
            gen.registrarErrorSemantico(ap.linea,
                "La entidad '" + ap.nombreAmigo
                + "' declarada como friend no existe como clase o función.");
        } else {
            String uso = regAmigo.getUso();
            boolean esValido = uso.equalsIgnoreCase("nombre_clase")
                            || uso.equalsIgnoreCase("nombre_funcion")
                            || uso.equalsIgnoreCase("metodo");
            if (!esValido) {
                gen.registrarErrorSemantico(ap.linea,
                    "La entidad '" + ap.nombreAmigo
                    + "' declarada como friend no es una clase ni una función (uso: " + uso + ").");
            }
        }
    }
    amigosPendientes.clear();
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
//#line 866 "Parser.java"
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
        validarAmigosPendientes();
      }
break;
case 2:
//#line 36 "gramatica.y"
{
        NodoArbol nombre = gen.crearHojaAST((RegistroTS) val_peek(7).obj);
        NodoArbol decls = (NodoArbol) val_peek(5).obj;
        NodoArbol cuerpo = (NodoArbol) val_peek(3).obj;
        NodoArbol raiz = gen.crearNodoAST("PROGRAMA", nombre, decls);
        if (raiz != null){
          raiz.setTer(cuerpo);
        }
        gen.setRaizAST(raiz);
        yyval = new ParserVal(raiz);
      }
break;
case 5:
//#line 56 "gramatica.y"
{ yyval = new ParserVal(secuencia((NodoArbol) val_peek(1).obj, (NodoArbol) val_peek(0).obj)); }
break;
case 6:
//#line 58 "gramatica.y"
{ yyval = new ParserVal((Object) null); }
break;
case 11:
//#line 67 "gramatica.y"
{
        yyerrflag = 0;
        yyerror("Declaración inválida; se resincroniza en ';'.");
        yyval = new ParserVal((Object) null);
      }
break;
case 12:
//#line 75 "gramatica.y"
{ yyval = new ParserVal((Object) "USHORTINT"); }
break;
case 13:
//#line 76 "gramatica.y"
{ yyval = new ParserVal((Object) "DOUBLEF"); }
break;
case 14:
//#line 77 "gramatica.y"
{ yyval = new ParserVal((Object) ((RegistroTS) val_peek(0).obj).getLexema()); }
break;
case 15:
//#line 82 "gramatica.y"
{
        ArrayList<RegistroTS> lista = new ArrayList<>();
        lista.add((RegistroTS) val_peek(0).obj);
        yyval = new ParserVal(lista);
      }
break;
case 16:
//#line 88 "gramatica.y"
{
        @SuppressWarnings("unchecked")
        ArrayList<RegistroTS> lista = (ArrayList<RegistroTS>) val_peek(2).obj;
        lista.add((RegistroTS) val_peek(0).obj);
        yyval = val_peek(2);
      }
break;
case 17:
//#line 98 "gramatica.y"
{
        ArrayList<RegistroTS> regs = declararListaVariables((String) val_peek(2).obj,
                (List<RegistroTS>) val_peek(1).obj, lexico.getNroLinea(), "public");
        registrarEstructura("Declaración de variables");
        NodoArbol nodo = gen.crearNodoAST("VAR_DECL", null, null);
        nodo.setInfo(regs);
        yyval = new ParserVal(nodo);
      }
break;
case 18:
//#line 111 "gramatica.y"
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
case 19:
//#line 145 "gramatica.y"
{
        ArrayList<RegistroTS> lista = new ArrayList<>();
        lista.add((RegistroTS) val_peek(0).obj);
        yyval = new ParserVal(lista);
      }
break;
case 20:
//#line 151 "gramatica.y"
{
        ArrayList<RegistroTS> lista = (ArrayList<RegistroTS>) val_peek(2).obj;
        lista.add((RegistroTS) val_peek(0).obj);
        yyval = val_peek(2);
      }
break;
case 21:
//#line 160 "gramatica.y"
{
        NodoArbol n = (NodoArbol) val_peek(0).obj;
        yyval = new ParserVal(n.getRegTS());
      }
break;
case 22:
//#line 165 "gramatica.y"
{
        aplicarSignoNegativo(val_peek(0));
        NodoArbol n = (NodoArbol) val_peek(0).obj;
        yyval = new ParserVal(n.getRegTS());
      }
break;
case 23:
//#line 175 "gramatica.y"
{
        InfoFuncion info = (InfoFuncion) val_peek(5).obj;
        NodoArbol decls = (NodoArbol) val_peek(4).obj;
        NodoArbol cuerpo = (NodoArbol) val_peek(2).obj;
        yyval = new ParserVal(cerrarFuncion(info, decls, cuerpo));
      }
break;
case 24:
//#line 185 "gramatica.y"
{
        yyval = new ParserVal(abrirFuncion((String) val_peek(5).obj, (RegistroTS) val_peek(3).obj,
                (List<ParametroFormal>) val_peek(1).obj, "nombre_funcion", "public"));
      }
break;
case 25:
//#line 190 "gramatica.y"
{
        yyerrflag = 0;
        yyerror("Parámetros formales inválidos en la función; se resincroniza al cerrar paréntesis.");
        yyval = new ParserVal(abrirFuncion((String) val_peek(5).obj, (RegistroTS) val_peek(3).obj, new ArrayList<>(), "nombre_funcion", "public"));
      }
break;
case 26:
//#line 199 "gramatica.y"
{
        ArrayList<ParametroFormal> lista = new ArrayList<>();
        lista.add(new ParametroFormal(((RegistroTS) val_peek(0).obj).getLexema(), (String) val_peek(1).obj));
        yyval = new ParserVal(lista);
      }
break;
case 27:
//#line 205 "gramatica.y"
{
        ArrayList<ParametroFormal> lista = (ArrayList<ParametroFormal>) val_peek(3).obj;
        lista.add(new ParametroFormal(((RegistroTS) val_peek(0).obj).getLexema(), (String) val_peek(1).obj));
        yyval = val_peek(3);
      }
break;
case 28:
//#line 216 "gramatica.y"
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
case 29:
//#line 232 "gramatica.y"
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
case 33:
//#line 260 "gramatica.y"
{
        declararListaVariables((String) val_peek(2).obj, (List<RegistroTS>) val_peek(1).obj, lexico.getNroLinea(), "public");
        registrarEstructura("Atributo de clase");
      }
break;
case 34:
//#line 265 "gramatica.y"
{
        declararListaVariables((String) val_peek(2).obj, (List<RegistroTS>) val_peek(1).obj, lexico.getNroLinea(), "private");
        registrarEstructura("Atributo privado de clase");
      }
break;
case 35:
//#line 270 "gramatica.y"
{
        InfoFuncion info = (InfoFuncion) val_peek(5).obj;
        cerrarFuncion(info, (NodoArbol) val_peek(4).obj, (NodoArbol) val_peek(2).obj);
        registrarEstructura("Método de clase");
      }
break;
case 36:
//#line 276 "gramatica.y"
{
        registrarAmigo(((RegistroTS) val_peek(1).obj).getLexema());
        registrarEstructura("Declaración friend");
      }
break;
case 37:
//#line 281 "gramatica.y"
{
        procesarHerencia((List<RegistroTS>) val_peek(1).obj);
        registrarEstructura("Herencia");
      }
break;
case 38:
//#line 286 "gramatica.y"
{
        yyerrflag = 0;
        yyerror("Miembro de clase inválido; se resincroniza en ';'.");
      }
break;
case 39:
//#line 294 "gramatica.y"
{
        yyval = new ParserVal(abrirFuncion((String) val_peek(5).obj, (RegistroTS) val_peek(3).obj,
                (List<ParametroFormal>) val_peek(1).obj, "metodo", "public"));
      }
break;
case 40:
//#line 299 "gramatica.y"
{
        yyval = new ParserVal(abrirFuncion((String) val_peek(5).obj, (RegistroTS) val_peek(3).obj,
                (List<ParametroFormal>) val_peek(1).obj, "metodo", "private"));
      }
break;
case 41:
//#line 304 "gramatica.y"
{
        yyval = new ParserVal(abrirFuncion((String) val_peek(4).obj, (RegistroTS) val_peek(3).obj,
                (List<ParametroFormal>) val_peek(1).obj, "metodo", "public"));
      }
break;
case 42:
//#line 309 "gramatica.y"
{
        yyval = new ParserVal(abrirFuncion((String) val_peek(4).obj, (RegistroTS) val_peek(3).obj,
                (List<ParametroFormal>) val_peek(1).obj, "metodo", "private"));
      }
break;
case 43:
//#line 319 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 44:
//#line 321 "gramatica.y"
{
        yyval = val_peek(2);
        registrarEstructura("Bloque compuesto");
      }
break;
case 45:
//#line 329 "gramatica.y"
{ yyval = new ParserVal(secuencia((NodoArbol) val_peek(1).obj, (NodoArbol) val_peek(0).obj)); }
break;
case 46:
//#line 331 "gramatica.y"
{ yyval = new ParserVal((Object) null); }
break;
case 48:
//#line 337 "gramatica.y"
{ yyval = val_peek(1); }
break;
case 52:
//#line 342 "gramatica.y"
{
        yyerrflag = 0;
        yyerror("Sentencia inválida; se resincroniza en ';'.");
        yyval = new ParserVal((Object) null);
      }
break;
case 53:
//#line 351 "gramatica.y"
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
case 54:
//#line 366 "gramatica.y"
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
case 55:
//#line 393 "gramatica.y"
{
        NodoArbol cond = gen.crearNodoAST("cond", (NodoArbol) val_peek(5).obj, null);
        NodoArbol cuerpo = gen.crearNodoAST("cuerpo", (NodoArbol) val_peek(3).obj, (NodoArbol) val_peek(2).obj);
        NodoArbol nodo = gen.crearNodoAST("IF", cond, cuerpo);
        registrarEstructura("Sentencia IF");
        yyval = new ParserVal(nodo);
      }
break;
case 56:
//#line 401 "gramatica.y"
{
            yyerrflag = 0;
            yyerror("Falta 'end_if;' al finalizar la sentencia IF-ELSE.");
            NodoArbol cond = gen.crearNodoAST("cond", (NodoArbol) val_peek(4).obj, null);
            NodoArbol cuerpo = gen.crearNodoAST("cuerpo", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj);
            NodoArbol nodo = gen.crearNodoAST("IF", cond, cuerpo);
            yyval = new ParserVal(nodo);
        }
break;
case 57:
//#line 413 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 58:
//#line 415 "gramatica.y"
{ yyval = new ParserVal((Object) null); }
break;
case 59:
//#line 419 "gramatica.y"
{ 
        NodoArbol cond = gen.crearNodoAST("cond", (NodoArbol) val_peek(3).obj, null); 
        NodoArbol cuerpo = gen.crearNodoAST("cuerpo", (NodoArbol) val_peek(0).obj, null); 
        NodoArbol nodo = gen.crearNodoAST("WHILE", cond, cuerpo); 
        registrarEstructura("Sentencia WHILE-REPEAT"); 
        yyval = new ParserVal(nodo); 
    }
break;
case 60:
//#line 427 "gramatica.y"
{
            yyerror("Falta la palabra reservada 'repeat' en la sentencia WHILE.");
        }
break;
case 61:
//#line 431 "gramatica.y"
{
            NodoArbol cond = gen.crearNodoAST("cond", (NodoArbol) val_peek(3).obj, null);
            NodoArbol cuerpo = gen.crearNodoAST("cuerpo", (NodoArbol) val_peek(0).obj, null);
            NodoArbol nodo = gen.crearNodoAST("WHILE", cond, cuerpo);
            yyval = new ParserVal(nodo);
        }
break;
case 62:
//#line 438 "gramatica.y"
{ 
        yyerrflag = 0; /* Reinicia la bandera interna de error en BYACC/J (equivalente a yyerrok en Java) */
        yyerror("[RECUPERACIÓN] Error sintáctico en la condición del WHILE; resincronizado en REPEAT."); 
        NodoArbol cond = gen.crearNodoAST("cond", null, null); 
        NodoArbol cuerpo = gen.crearNodoAST("cuerpo", (NodoArbol) val_peek(0).obj, null); 
        NodoArbol nodo = gen.crearNodoAST("WHILE", cond, cuerpo); 
        yyval = new ParserVal(nodo); 
      }
break;
case 63:
//#line 450 "gramatica.y"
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
case 64:
//#line 466 "gramatica.y"
{
        NodoArbol hoja = gen.crearHojaAST((RegistroTS) val_peek(1).obj);
        NodoArbol nodo = gen.crearNodoAST("POUT", hoja, null);
        registrarEstructura("Sentencia POUT (cadena)");
        yyval = new ParserVal(nodo);
      }
break;
case 65:
//#line 473 "gramatica.y"
{
        NodoArbol nodo = gen.crearNodoAST("POUT", (NodoArbol) val_peek(1).obj, null);
        registrarEstructura("Sentencia POUT (expresión)");
        yyval = new ParserVal(nodo);
      }
break;
case 66:
//#line 479 "gramatica.y"
{
          yyerror("Falta argumento en sentencia POUT.");
          yyval = new ParserVal((Object) null);
      }
break;
case 67:
//#line 489 "gramatica.y"
{
        NodoArbol nodo = gen.verificarYConvertirTipos((String) val_peek(1).obj,
                (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea());
        yyval = new ParserVal(nodo);
      }
break;
case 68:
//#line 497 "gramatica.y"
{ yyval = new ParserVal((Object) "=="); }
break;
case 69:
//#line 498 "gramatica.y"
{ yyval = new ParserVal((Object) "!="); }
break;
case 70:
//#line 499 "gramatica.y"
{ yyval = new ParserVal((Object) ">="); }
break;
case 71:
//#line 500 "gramatica.y"
{ yyval = new ParserVal((Object) "<="); }
break;
case 72:
//#line 501 "gramatica.y"
{ yyval = new ParserVal((Object) ">"); }
break;
case 73:
//#line 502 "gramatica.y"
{ yyval = new ParserVal((Object) "<"); }
break;
case 74:
//#line 507 "gramatica.y"
{ yyval = new ParserVal(gen.verificarYConvertirTipos("+", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea())); }
break;
case 75:
//#line 509 "gramatica.y"
{ yyval = new ParserVal(gen.verificarYConvertirTipos("-", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea())); }
break;
case 76:
//#line 511 "gramatica.y"
{ yyval = new ParserVal(gen.verificarYConvertirTipos("*", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea())); }
break;
case 77:
//#line 513 "gramatica.y"
{ yyval = new ParserVal(gen.verificarYConvertirTipos("/", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj, lexico.getNroLinea())); }
break;
case 78:
//#line 515 "gramatica.y"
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
case 79:
//#line 527 "gramatica.y"
{ yyval = val_peek(1); }
break;
case 80:
//#line 529 "gramatica.y"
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
case 81:
//#line 544 "gramatica.y"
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
case 82:
//#line 556 "gramatica.y"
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
case 83:
//#line 590 "gramatica.y"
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
case 84:
//#line 609 "gramatica.y"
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
case 85:
//#line 626 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 86:
//#line 631 "gramatica.y"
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
case 87:
//#line 641 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 88:
//#line 643 "gramatica.y"
{
        aplicarSignoNegativo(val_peek(0));
        yyval = val_peek(0);
      }
break;
case 89:
//#line 651 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 90:
//#line 653 "gramatica.y"
{
        NodoArbol nodo = gen.crearNodoAST(",", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj);
        yyval = new ParserVal(nodo);
      }
break;
case 91:
//#line 661 "gramatica.y"
{ yyval = val_peek(1); }
break;
case 92:
//#line 663 "gramatica.y"
{ yyval = new ParserVal((Object) null); }
break;
case 93:
//#line 668 "gramatica.y"
{ yyval = val_peek(0); }
break;
case 94:
//#line 670 "gramatica.y"
{
        NodoArbol nodo = gen.crearNodoAST(",", (NodoArbol) val_peek(2).obj, (NodoArbol) val_peek(0).obj);
        yyval = new ParserVal(nodo);
      }
break;
case 95:
//#line 678 "gramatica.y"
{ yyval = new ParserVal(gen.crearHojaAST((RegistroTS) val_peek(0).obj)); }
break;
case 96:
//#line 680 "gramatica.y"
{
        validarConstanteDoublef(val_peek(0));
        yyval = new ParserVal(gen.crearHojaAST((RegistroTS) val_peek(0).obj));
      }
break;
//#line 1718 "Parser.java"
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
