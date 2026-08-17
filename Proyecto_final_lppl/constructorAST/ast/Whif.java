package ast;

import java.util.LinkedList;
import errors.ErrorSemantico;
import errors.TipoError;

public class Whif extends Instruccion {

    private E condicionWhile;  // condición del while
    private E condicionIf;     // condición del if dentro del while
    private LinkedList<Instruccion> bodyIfTrue;
    private LinkedList<Instruccion> bodyIfFalse;

    public Whif(E condicionWhile, E condicionIf, 
                LinkedList<Instruccion> bodyIfTrue, 
                LinkedList<Instruccion> bodyIfFalse) {
        this.condicionWhile = condicionWhile;
        this.condicionIf = condicionIf;
        this.bodyIfTrue = bodyIfTrue;
        this.bodyIfFalse = bodyIfFalse;
    }

    @Override
    public KindI kind() { return KindI.CONDICIONAL; }

    @Override
    public String toString() {
        String s = "WHIF (" + condicionWhile + "; " + condicionIf + "):\n";
        s += "  TRUE:\n";
        for (Instruccion i : bodyIfTrue) s += "    " + i;
        s += "  FALSE:\n";
        for (Instruccion i : bodyIfFalse) s += "    " + i;
        s += "ENDWHIF\n";
        return s;
    }

    @Override
    public void bind(TableStack bind_info, LinkedList<ErrorSemantico> errors) {
        condicionWhile.bind(bind_info, errors);
        condicionIf.bind(bind_info, errors);

        bind_info.push();
        for (Instruccion i : bodyIfTrue) i.bind(bind_info, errors);
        for (Instruccion i : bodyIfFalse) i.bind(bind_info, errors);
        bind_info.pop();
    }

    @Override
    public void checkTypes(LinkedList<ErrorSemantico> errors) {
        condicionWhile.checkTypes(errors);
        condicionIf.checkTypes(errors);

        if (condicionWhile.getType() != Type.BOOL) {
            errors.add(new ErrorSemantico(condicionWhile, TipoError.TYPECOND));
        }
        if (condicionIf.getType() != Type.BOOL) {
            errors.add(new ErrorSemantico(condicionIf, TipoError.TYPECOND));
        }

        for (Instruccion i : bodyIfTrue) i.checkTypes(errors);
        for (Instruccion i : bodyIfFalse) i.checkTypes(errors);
    }

    @Override
    public void execute() {
        while (condicionWhile.execute() == 1) {
            if (condicionIf.execute() == 1) {
                for (Instruccion i : bodyIfTrue) i.execute();
            } else {
                for (Instruccion i : bodyIfFalse) i.execute();
            }
        }
    }
}
