import java.lang.annotation.Annotation;
@FunctionalInterface
interface Lamda
{
    public void show();
}
public class lam
{
    public static void main (String arg[]){
        Lamda l=
        ()->{
            System.out.println("Hello");

        };
        l.show();
    }
}