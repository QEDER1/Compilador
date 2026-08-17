package ast;

import java.util.LinkedList;
import errors.ErrorSemantico;
import errors.TipoError;

public class EUn extends E {
    private E opnd;     
    private UnOps op;   

    public EUn(UnOps op, E opnd) {
        this.op = op;
        this.opnd = opnd;
    }

    public E opnd() { return opnd; }
    public UnOps op() { return op; }

    @Override
    public KindE kind() { return KindE.EUN; }

    @Override
    public String toString() {
        String opstr = "";
        switch(op) {
            case NOT: opstr = "!"; break;
        }
        return "(" + opstr + opnd + ")";
    }

    @Override
    public void bind(TableStack bind_info, LinkedList<ErrorSemantico> errors){
        opnd.bind(bind_info, errors);
    }

    @Override
    public void checkTypes(LinkedList<ErrorSemantico> errors){
        opnd.checkTypes(errors);
        if (op == UnOps.NOT && opnd.getType() != Type.BOOL){
            errors.add(new ErrorSemantico(this, TipoError.TYPEOP));
        }
        type = Type.BOOL;
    }

    @Override
    public Integer execute() {
        Integer val = opnd.execute();
        switch(op) {
            case NOT: return (val == 0) ? 1 : 0;
            default: return 0;
        }
    }
}
