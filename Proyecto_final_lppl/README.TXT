Nombres: Alvaro Rodriguez Nubla, Ivan Fernandez Delgado, Hugo Morales Cañete.

Cartas aplicadas:
 
 1ª Carta de Porfavor:
 		Antes de cualquier asignacion se debe escribir porfavor ejemplo: porfavor ent x=0;
 2ª Carta de While + if:
 		Crear una instrucion que junte While + if = Whif, Whif es una intrucion talque whif(cond1;cond2)[Instruciones1 >> Instruciones2] dependiendo del valor de cond2 se ejecuta o instruciones 1 o instruciones 2 y cond1 es la condicion del bucle while
 		
 3ª Carta Variable favorita:
 	EL compilador nos avisa si hay una variable que solo ha sido asignada una vez de tal forma Favorita -> NombreVariable 


Nuevos tipos de datos:

REAL → números con decimales.

BOOL → valores lógicos (TRUE / FALSE).

Nuevas instrucciones / estructuras de control:

PORFAVOR → obligatorio antes de cada asignación o declaración con inicialización.

WHILE → bucle tradicional con condición booleana.

FOR → bucle con inicialización, condición y actualización (for(x=0; x<n; x++)).

WHIF → instrucción que combina WHILE + IF en un solo nodo:

condWhile → condición de repetición del bucle.

condIf → decide qué bloque ejecutar dentro del bucle ([...] >> [...]).

IF … ELSE → condicional clásico con bloques de instrucciones.

Declaraciones y asignaciones:

Declaraciones simples (ent x;, bool b;).

Declaraciones con inicialización (ent x = 5;, bool b = TRUE;).

Asignaciones (x = 10;) precedidas por PORFAVOR.

Expresiones y operadores:

Aritméticos: +, -, *.

Comparaciones: ==, !=, <, <=, >, >=.

Lógicos: AND, OR, NOT.

Soporte para expresiones anidadas con paréntesis.

Bloques de instrucciones:

Soporte para múltiples instrucciones dentro de CAP … CCIERRE o [ ... >> ... ] en WHIF.

Análisis semántico adicional:

Detección de variables favoritas → variables que reciben un valor exactamente una vez y nunca más.

Nodos AST correspondientes:

Instrucciones: Asignacion, Declaracion, DeclaracionAsignacion, While, For, Whif, Condicional.

Expresiones: EBin, EUn, Num, NumReal, BoolValue, Identificador.

Extensiones sintácticas en el parser:

Reconocimiento de PORFAVOR antes de asignaciones y declaraciones inicializadas.

Soporte de WHIF con sintaxis WHIF(condWhile; condIf)[ ... >> ... ].

Soporte completo de FOR y WHILE con paréntesis y bloques.

Mejoras generales:

Binding, chequeo de tipos y ejecución de todas las instrucciones nuevas.

Inclusión de REAL y BOOL en todas las expresiones y nodos de asignación.


Se da un programa de fallo de cada carta excepto la de Favorita porque no falla tan solo muestra si es favorita o no
Y luego se da un programa central input.txt donde esta todo implementado correctamente
