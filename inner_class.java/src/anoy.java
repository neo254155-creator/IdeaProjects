abstract class anoy {
    abstract void meth();
}
    class tes {
        public void outermeth() {
            anoy a = new anoy() {
                public void meth() {
                    System.out.println("adi");
                }

            };
            a.meth();

        }
    }
class tes1{
    public static void main (String args[]){
        tes o=new tes ();
        o.outermeth();
    }
}