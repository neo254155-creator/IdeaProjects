
     class Rectangle {
         int length;
         int breadth;

        public  Rectangle() {
             length = breadth = 1;
         }

        public Rectangle(int l, int b) {
             length = l;
             breadth = b;
         }

     }


     class Cuboid extends Rectangle {
         int height;

         Cuboid() {
             height = 1;
         }

         Cuboid(int h) {
             height = h;
         }

         Cuboid(int l, int b, int h) {
             super(l, b);
             height = h;
         }

         int volume() {
             return length * breadth * height;
         }
     }


     class SuperConst {
         public static void main(String[] args) {

             Cuboid c = new Cuboid(5, 3, 10);
             System.out.println(c.volume());
         }
     }


