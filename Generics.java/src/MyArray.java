public class MyArray<T> {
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
        MyArray A=new MyArray<>();
        A.append(10);
        A.append(20);
        A.append(30);
        A.append(40);
        A.append(new String("adi"));
        A.display();
    }
    

    
}
