package param.PARAM2;
import java.lang.annotation.Annotation;
@FunctionalInterface
interface Param1{
    public void display(int a,int b);
}
class para{
    public static void main (String args[]){
        Param1 q=(a,b)->{return a+b;};
        System.out.println(q.add(10,20));

    }

        }