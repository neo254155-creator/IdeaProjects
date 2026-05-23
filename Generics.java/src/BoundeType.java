public class BoundeType<T extends Number> {
     
    T arr[]=(T[])new Object[10];
    int length=0;
    public T append (T V){
        arr[length++]=V;
        return V;
    }
    public void display() {
        for(int i=0;i<length;i++)
        {
            System.out.println(arr[i]);
        }
    }
    public static void main (String args[]){
        BoundeType<Float> A=new BoundeType<>();
        A.append(10f);
        A.append(20f);
        A.append(30f);
        A.append(40f);
        // A.append(new String("adi"));
        A.display();
    }
    

    
}
