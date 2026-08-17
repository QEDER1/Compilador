package ast;
import java.util.LinkedList;
import errors.ErrorSemantico;

public class NumReal extends E {
    private String v;

    public NumReal(String v) {
        this.v = v;
    }

    public String num() { return v; }
    public KindE kind() { return KindE.NUM; }
    public String toString() { return v; }

    public void bind(TableStack bind_info, LinkedList<ErrorSemantico> errors){}

    public void checkTypes(LinkedList<ErrorSemantico> errors){
        type = Type.NUM;
    }

    public Integer execute(){
        return (int) Double.parseDouble(v);
    }
}
