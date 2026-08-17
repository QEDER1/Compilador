package ast;
import java.util.LinkedList;
import errors.ErrorSemantico;
import errors.TipoError;

public class EBin extends E {
    private E opnd1;
    private E opnd2;
    private BinOps op;    

    public EBin(BinOps op, E opnd1, E opnd2) {
        this.op = op;
        this.opnd1 = opnd1;
        this.opnd2 = opnd2;
    }

    public E opnd1() { return opnd1; }
    public E opnd2() { return opnd2; }
    public KindE kind() { return KindE.EBIN; }

    public String toString() {
        String opstr = "";
        switch(op) {
            case MAS:         opstr = "+"; break;
            case MENOS:       opstr = "-"; break;
            case MULT:        opstr = "*"; break;
            case IGUAL:       opstr = "=="; break;
            case DISTINTO:    opstr = "!="; break;
            case MAYOR:       opstr = ">"; break;
            case MENOR:       opstr = "<"; break;
            case MAYORIGUAL:  opstr = ">="; break;
            case MENORIGUAL:  opstr = "<="; break;
            case AND:         opstr = "&&"; break;
            case OR:          opstr = "||"; break;
            default:          break;
        }
        return opnd1 + " " + opstr + " " + opnd2;
    }

    public void bind(TableStack bind_info, LinkedList<ErrorSemantico> errors){
        opnd1.bind(bind_info, errors);
        opnd2.bind(bind_info, errors);
    }

    public void checkTypes(LinkedList<ErrorSemantico> errors){
        opnd1.checkTypes(errors);
        opnd2.checkTypes(errors);

        Type left_type = opnd1.getType();
        Type right_type = opnd2.getType();

        switch(op) {
            case MAS:
            case MENOS:
            case MULT:
                if (left_type != Type.NUM || right_type != Type.NUM){
                    errors.add(new ErrorSemantico(this, TipoError.TYPEOP));
                }
                type = Type.NUM;
                break;

            case IGUAL:
            case DISTINTO:
                if (left_type != right_type){
                    errors.add(new ErrorSemantico(this, TipoError.TYPEOP));
                }
                type = Type.BOOL;
                break;

            case MAYOR:
            case MENOR:
            case MAYORIGUAL:
            case MENORIGUAL:
                if (left_type != Type.NUM || right_type != Type.NUM){
                    errors.add(new ErrorSemantico(this, TipoError.TYPEOP));
                }
                type = Type.BOOL;
                break;

            case AND:
            case OR:
                if (left_type != Type.BOOL || right_type != Type.BOOL){
                    errors.add(new ErrorSemantico(this, TipoError.TYPEOP));
                }
                type = Type.BOOL;
                break;

            default:
                type = null;
                break;
        }
    }

    public Integer execute(){
        Integer left_value = opnd1.execute();
        Integer right_value = opnd2.execute();
        Integer value = 0;

        switch(op) {
            case MAS: value = left_value + right_value; break;
            case MENOS: value = left_value - right_value; break;
            case MULT: value = left_value * right_value; break;
            case IGUAL: value = (left_value.equals(right_value)) ? 1 : 0; break;
            case DISTINTO: value = (!left_value.equals(right_value)) ? 1 : 0; break;
            case MAYOR: value = (left_value > right_value) ? 1 : 0; break;
            case MENOR: value = (left_value < right_value) ? 1 : 0; break;
            case MAYORIGUAL: value = (left_value >= right_value) ? 1 : 0; break;
            case MENORIGUAL: value = (left_value <= right_value) ? 1 : 0; break;
            case AND: value = (left_value == 1 && right_value == 1) ? 1 : 0; break;
            case OR: value = (left_value == 1 || right_value == 1) ? 1 : 0; break;
            default: value = 0; break;
        }

        return value;
    }
}
