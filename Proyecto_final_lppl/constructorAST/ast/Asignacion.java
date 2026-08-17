package ast;

import java.util.LinkedList;
import errors.ErrorSemantico;
import errors.TipoError;

public class Asignacion extends Instruccion {
    private String variable;
    private E valor;

    private Declaracion variable_binding;

    public Asignacion(String variable, E valor) {
        this.variable = variable;
        this.valor = valor;
    }

    @Override
    public KindI kind() {
        return KindI.ASIGNACION;
    }

    @Override
    public String toString() {
        return "ASIG: " + variable + " -> " + valor + "\n";
    }

    @Override
    public void bind(TableStack bind_info, LinkedList<ErrorSemantico> errors) {
        Declaracion lookup_variable = bind_info.lookup(variable);
        if (lookup_variable == null) {
            errors.add(new ErrorSemantico(this, TipoError.NOIDEN));
        } else {
            variable_binding = lookup_variable;
        }
        valor.bind(bind_info, errors);
    }

    @Override
    public void checkTypes(LinkedList<ErrorSemantico> errors) {
        Type left_type = variable_binding.getType();

        valor.checkTypes(errors);
        Type right_type = valor.getType();

        if (left_type != right_type) {
            errors.add(new ErrorSemantico(this, TipoError.TYPEASIG));
        }
    }

    public void execute() {
        Integer value = valor.execute();
        variable_binding.setValue(value);
    }
    public String getVariable() {
    return variable;
}

}
