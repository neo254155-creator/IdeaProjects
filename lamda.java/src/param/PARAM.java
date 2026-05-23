package param;

import java.sql.SQLOutput;

@FunctionalInterface
    interface Param {
    public void display(String a);
}
class para1{
    public static void main (String arg[]){
        Param p=(a)->{System.out.println(a);

        };
        p.display("yoooo");
    }
}


