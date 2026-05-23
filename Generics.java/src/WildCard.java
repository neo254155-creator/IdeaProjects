class A{}
class B extends A{}
class C extends B{}
class MyArray<T> {
     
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
}



class WildCard {
         static void showData(MyArray<? > obj){
            obj.display();
        }
    public static void main (String args[]){
   
            MyArray ma=new MyArray<>();
            ma.append(10);
            ma.append(20);
            MyArray  ma1=new MyArray<>();
            ma1.append ("Aditya");
            ma1.append ("Kumar");
            ma1.append("chaubey");
            showData(ma);
            showData(ma1);

        }
    }


