import java.util.ArrayList;
import java.util.List;
public class listMeth {
    public static void main (String args[]){
     ArrayList<Integer> al1=new ArrayList<>(10);
        
        ArrayList<Integer> al2=new ArrayList<>(List.of(50,60,70,80,90));
        
        al1.add(10);
        al1.add(0,5);
        //al1.addAll(al2);
        al1.addAll(1,al2);
        al1.add(5,70);
        al1.set(6,100);
}
}