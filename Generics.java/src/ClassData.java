import java.lang.*;
public class ClassData<T> {
  
   private T obj ;
   public void set (T data){
      obj =data;
   }
   public T get(){
      return obj;
   }
   public static void main(String args[]){
      ClassData<Integer> O = new ClassData<Integer>();
      O.set(10);
      System.out.println("Integer Value: "+O.get());
   }

    
}
