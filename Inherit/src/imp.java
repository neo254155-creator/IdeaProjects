//its overridind not loading 

class Super
{
    void display()
    {
        System.out.println("Super display.");

    }
}

class Sub extends Super
{

    public void display()                             //if we do display(int a)--its overloading
    {
        System.out.println("Sub diaplay.");

    }
}
class OverrideRules {

    public static void main(String[] args) {

        Sub s=new Sub();

    }

}