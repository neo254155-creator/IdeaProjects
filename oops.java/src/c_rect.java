 class rect {
    public double length;
    public double breadth;

    public double area() {
        return length * breadth;
    }

    public double perimeter() {
        return 2 * (length + breadth);
    }
}
class rectangle{
    public static void main (String args[])
    {
        rect r1=new rect();
        r1.length=5;
        r1.breadth=5;
        System.out.println (r1.area());
        System.out.println (r1.perimeter());

    }
}



