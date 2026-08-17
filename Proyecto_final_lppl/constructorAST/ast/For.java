package ast;
import java.util.LinkedList;
import errors.ErrorSemantico;
import errors.TipoError;

public class For extends Instruccion {
    private Instruccion init;
    private E condicion;
    private Instruccion update;
    private LinkedList<Instruccion> body;

    public For(Instruccion init, E condicion, Instruccion update, LinkedList<Instruccion> body) {
        this.init = init;
        this.condicion = condicion;
        this.update = update;
        this.body = body;
    }

    @Override
    public KindI kind() { return KindI.CONDICIONAL; }

    @Override
    public String toString() {
        String s = "FOR (" + init + "; " + condicion + "; " + update + "):\n";
        for (Instruccion i : body) s += i;
        s += "ENDFOR\n";
        return s;
    }

    @Override
    public void bind(TableStack bind_info, LinkedList<ErrorSemantico> errors){
        bind_info.push();
        init.bind(bind_info, errors);
        condicion.bind(bind_info, errors);
        update.bind(bind_info, errors);
        for (Instruccion i : body) i.bind(bind_info, errors);
        bind_info.pop();
    }

    @Override
    public void checkTypes(LinkedList<ErrorSemantico> errors){
        init.checkTypes(errors);
        condicion.checkTypes(errors);
        Type cond_type = condicion.getType();
        if (cond_type != Type.BOOL) errors.add(new ErrorSemantico(condicion, TipoError.TYPECOND));
        update.checkTypes(errors);
        for (Instruccion i : body) i.checkTypes(errors);
    }

    @Override
    public void execute() {
        init.execute();
        while (condicion.execute() == 1) {
            for (Instruccion i : body) i.execute();
            update.execute();
        }
    }
}
