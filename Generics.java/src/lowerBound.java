class A{}
class B extends A{}
class C extends B{}
class MyArray<T>{
    T arr[]=(T[])new Object [10];
    int length=0;
    public T append (T V){
        arr[length++]=V;
        return V;
    }
    public void display(){
        for(int i=0;i<length;i++)
        {
            System.out.println(arr[i]);
        }
    }
    class lowerBound {
        static void Data(MyArray<? super B> obj){
            obj.display();
        }
        public static void main (String args[]){
            MyArray <B> m=new MyArray<>();
            MyArray <A> m1=new MyArray<>();
            Data(m);
            Data(m1);
           
        }

    }
}