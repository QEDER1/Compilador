package alex;

import errors.GestionErroresTiny;

%%
%cup
%line
%column
%class AnalizadorLexicoTiny
%unicode
%public

%{
  private ALexOperations ops;
  private GestionErroresTiny errores;
  public String lexema() {return yytext();}
  public int fila() {return yyline+1;}
  public int columna() {return yycolumn+1;}
  public void fijaGestionErrores(GestionErroresTiny errores) {
   this.errores = errores;
  }
%}

%eofval{
  return ops.unidadEof();
%eofval}

%init{
  ops = new ALexOperations(this);
%init}

letra  = ([A-Z]|[a-z])
digitoPositivo = [1-9]
digito = ({digitoPositivo}|0)
numeroEntero = {digitoPositivo}{digito}*|0
separador = [ \t\r\b\n]
comentario = \#[^\#]*\# 
identificador = {letra}({letra}|{digito})*(_({letra}|{digito})+)*

real = {numeroEntero}\.{digito}+ 

operadorIgualIgual = \=\=
operadorMenorIgual = \<\=
operadorMayorIgual = \>\=
operadorDistinto = \!\=
operadorAnd = \&\&
operadorOr = \|\|
operadorSuma = \+
operadorResta = \-
operadorMultiplicacion = \*
operadorIgual = \=
operadorMenor = \<
operadorMayor = \>
operadorNot = \!

parentesisApertura = \(
parentesisCierre = \)
corcheteApertura = \[
corcheteCierre = \]
puntocoma = \;

true = verdadero
false = falso
if = si
else = sino
while = mientras
int = ent
bool = bool
operadorFor = for
porfavor = porfavor
whif=whif

%%

{separador}               {}
{comentario}              {}

{if}                      {return ops.unidadIf();}
{else}                    {return ops.unidadElse();}
{while}                   {return ops.unidadWhile();}
{whif}                    {return ops.unidadWhif();}
{operadorFor}             {return ops.unidadFor();}

{int}                     {return ops.unidadTipoEnt();}
{bool}                    {return ops.unidadTipoBool();}
{false}                   {return ops.unidadFalse();}
{true}                    {return ops.unidadTrue();}
{porfavor}                {return ops.unidadPorfavor();}

{operadorIgualIgual}      {return ops.unidadIgualIgual();}
{operadorMenorIgual}      {return ops.unidadMenorIgual();}
{operadorMayorIgual}      {return ops.unidadMayorIgual();}
{operadorDistinto}        {return ops.unidadDistinto();}
{operadorAnd}             {return ops.unidadAnd();}
{operadorOr}              {return ops.unidadOr();}

{operadorIgual}           {return ops.unidadIgual();}
{operadorMenor}           {return ops.unidadMenor();}
{operadorMayor}           {return ops.unidadMayor();}
{operadorNot}             {return ops.unidadNot();}
{operadorSuma}            {return ops.unidadSuma();}
{operadorResta}            {return ops.unidadSuma();}
{operadorMultiplicacion}  {return ops.unidadMultiplicacion();}

{parentesisApertura}      {return ops.unidadPAp();}
{parentesisCierre}        {return ops.unidadPCierre();} 
{corcheteApertura}        {return ops.unidadCAp();}
{corcheteCierre}          {return ops.unidadCCierre();} 
{puntocoma}               {return ops.unidadPuntoComa();}

{real}                    {return ops.unidadReal();}
{numeroEntero}            {return ops.unidadEnt();}
{identificador}           {return ops.unidadId();}

[^]                       {ops.error();}
