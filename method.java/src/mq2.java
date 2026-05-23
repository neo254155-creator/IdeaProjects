public class mq2 {
    static int calculateArea(int l,int b){
      int area=l*b;
      return area;
    }
    static float calculateArea(int r){
        float area=3.141f*r*r;
        return area;
    }
    public static void main (String args[]){
        int radius = 5;
        float circleArea = calculateArea(radius); // Calls the second method
        System.out.println("Area of the circle is: " + circleArea);
    }
}








