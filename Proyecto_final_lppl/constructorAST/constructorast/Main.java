package constructorast;

import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import alex.AnalizadorLexicoTiny;
import ast.Instruccion;
import ast.TableStack;
import ast.Declaracion;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import ast.Asignacion;
import ast.DeclaracionAsignacion;


import java.util.LinkedList;
import errors.ErrorSemantico;


public class Main {
   public static void main(String[] args) throws Exception {
     Reader input = new InputStreamReader(new FileInputStream(args[0]));
	 AnalizadorLexicoTiny alex = new AnalizadorLexicoTiny(input);
	 ConstructorAST constructorast = new ConstructorAST(alex);
	 LinkedList<Instruccion> program = (LinkedList<Instruccion>) constructorast.parse().value;
	 TableStack infoBinding = new TableStack();

	 // Analisis de identificadores
	 LinkedList<ErrorSemantico> errores = new LinkedList();
	 for (Instruccion i: program){
		i.bind(infoBinding, errores);
	 }

	 if (errores.size() != 0){
		for (ErrorSemantico e: errores){
			System.out.println(e+"\n");
		}
		System.exit(1);
	 }

	 // Analisis de tipos
	 for (Instruccion i: program){
		i.checkTypes(errores);
	 }
	 if (errores.size() != 0){
		for (ErrorSemantico e: errores){
			System.out.println(e+"\n");
		}
		System.exit(1);
	 }

	// Ejecución / generación código
HashMap<String, Integer> contadorAsignaciones = new HashMap<>();

        for (Instruccion instr : program) {

            
           if (instr instanceof Asignacion) {
    Asignacion a = (Asignacion) instr;
    String var = a.getVariable();
    contadorAsignaciones.put(var, contadorAsignaciones.getOrDefault(var, 0) + 1);
}

if (instr instanceof DeclaracionAsignacion) {
    DeclaracionAsignacion da = (DeclaracionAsignacion) instr;
    String var = da.getVariable();
    contadorAsignaciones.put(var, contadorAsignaciones.getOrDefault(var, 0) + 1);
}

            
        }

        
        for (Map.Entry<String, Integer> e : contadorAsignaciones.entrySet()) {
            if (e.getValue() == 1) {
                System.out.println("Favorita -> " + e.getKey());
            }
        }

	for (Instruccion i: program){
		i.execute();
	} 

	// Para mostrar la asignación final de las variables
	Set<Map.Entry<String, Declaracion>> variables_vivas = infoBinding.peek().entrySet();
	for (Map.Entry<String, Declaracion> entry : variables_vivas){
		Declaracion nodo = entry.getValue();
		System.out.println("Variable  " + entry.getKey() + " -> " + nodo.getValue());
	} 
 }
}   
   
