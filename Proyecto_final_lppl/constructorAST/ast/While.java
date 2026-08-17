package ast;
import java.util.LinkedList;
import errors.ErrorSemantico;
import errors.TipoError;

public class While extends Instruccion {
    private E condicion;
    private LinkedList<Instruccion> body;

    public While(E condicion, LinkedList<Instruccion> body) {
        this.condicion = condicion;
        this.body = body;
    }

    @Override
    public KindI kind() { return KindI.CONDICIONAL; }

    @Override
    public String toString() {
        String s = "WHILE " + condicion + ":\n";
        for (Instruccion i : body) s += i;
        s += "ENDWHILE\n";
        return s;
    }

    @Override
    public void bind(TableStack bind_info, LinkedList<ErrorSemantico> errors){
        condicion.bind(bind_info, errors);
        bind_info.push();
        for (Instruccion i : body) {
            i.bind(bind_info, errors);
        }
        bind_info.pop();
    }

    @Override
    public void checkTypes(LinkedList<ErrorSemantico> errors){
        condicion.checkTypes(errors);
        if (condicion.getType() != Type.BOOL) {
            errors.add(new ErrorSemantico(condicion, TipoError.TYPECOND));
        }
        for (Instruccion i : body) {
            i.checkTypes(errors);
        }
    }

    @Override
    public void execute() {
        while (condicion.execute() == 1) {
            for (Instruccion i : body) {
                i.execute();
            }
        }
    }
}
