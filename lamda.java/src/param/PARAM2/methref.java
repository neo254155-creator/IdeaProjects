package param.PARAM2;

@FunctionalInterface
interface Meth{
    public void display(String str);
}
class methref{
    public methref(String strr)
    {
        System.out.println(strr.toLowerCase());
    }
    public static void Reverse(String str)
    {
        StringBuffer st=new StringBuffer(str);
        st.reverse();
        System.out.println(st);
    }

    public static void main(String[] args) {
        Meth m = methref::Reverse;
         Meth md=methref::new;
        m.display("Hello World");
        md.display("HELLO WORLD");
    
    }   
}
