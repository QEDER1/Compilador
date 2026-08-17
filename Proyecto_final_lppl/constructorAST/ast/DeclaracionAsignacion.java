package ast;
import java.util.LinkedList;
import errors.ErrorSemantico;
import errors.TipoError;

public class DeclaracionAsignacion extends Instruccion {
    private Type type;
    private String name;
    private E valor;

    private Declaracion binding;

    public DeclaracionAsignacion(Type type, String name, E valor) {
        this.type = type;
        this.name = name;
        this.valor = valor;
    }

    @Override
    public KindI kind() { return KindI.DECLARACION; }

    @Override
    public String toString() {
        return "DEC-ASIG: " + type + " " + name + " -> " + valor + "\n";
    }

    public void bind(TableStack bind_info, LinkedList<ErrorSemantico> errors) {
        if (bind_info.contains_id_peek(name)) {
            errors.add(new ErrorSemantico(this, TipoError.DUPIDEN));
        }
        binding = new Declaracion(type, name);
        bind_info.add_id(name, binding);
        valor.bind(bind_info, errors);
    }

    public void checkTypes(LinkedList<ErrorSemantico> errors) {
        valor.checkTypes(errors);
        Type right_type = valor.getType();
        if (right_type == null || right_type != type) {
            errors.add(new ErrorSemantico(this, TipoError.TYPEASIG));
        }
    }

    public Type getType() {
        return type;
    }

    public void execute() {
        Integer value = valor.execute();
        binding.setValue(value);
    }
    public String getVariable() {
    return name;  
}

}
