class outer{
    static int x=10;
    static int y=9;
    static class inner {

        public void outertmeth() {
            System.out.println(x);
            System.out.println(y);
        }
    }

}
class test{
    public static void main (String args[]){
        outer.inner t=new outer.inner();        //calling the static inner class outside the outer without creting the object of outer
        t.outertmeth();

    }
}


