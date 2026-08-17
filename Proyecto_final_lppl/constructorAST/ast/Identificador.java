package ast;
import java.util.LinkedList;
import errors.ErrorSemantico;
import errors.ErrorEjecucion;
import errors.TipoError;

public class Identificador extends E {
    private String v;
    private Declaracion binding;

    public Identificador(String v) {
        this.v = v;
    }

    @Override
    public KindE kind() { return KindE.ID; }

    @Override
    public String toString() { return v; }

    @Override
    public void bind(TableStack bind_info, LinkedList<ErrorSemantico> errors) {
        Declaracion lookup_variable = bind_info.lookup(v);
        if (lookup_variable == null) {
            errors.add(new ErrorSemantico(this, TipoError.NOIDEN));
        } else {
            this.binding = lookup_variable;
        }
    }

    @Override
    public void checkTypes(LinkedList<ErrorSemantico> errors) {
        if (binding != null) {
            type = binding.getType();
        } else {
            type = null;
        }
    }

    @Override
    public Integer execute() {
        Integer value = binding.getValue();
        if (value == null) {
            ErrorEjecucion error = new ErrorEjecucion(this, TipoError.NOVALUE);
            error.gestionaError();
        }
        return value;
    }
}
