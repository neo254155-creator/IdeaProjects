import java.lang.*;

class Point implements Comparable {
    int x;
    int y;

    public Point(int x, int y) {//is used so that every Point object you create has its x and y values set immediately

        this.x = x;
        this.y = y;
    }

    public String toString() {
        return "x=" + x + " y=" + y;
    }

    public int compareTo(Object q) {
        Point p = (Point) q;

        if (this.x < p.x)
            return -1;
        else if (this.x > p.x)
            return 1;
        else {
            if (this.y < p.y)
                return -1;
            else if (this.y > p.y)
                return 1;
            else
                return 0;
        }
    }
}

class Tree {
    public static void main(String args[]) {
        TreeSet<Point> ts = new TreeSet<>();  //creates a sorted set that will store Point objects in order defined by compareTo

        Point o3 = new Point(1, 2);
        Point o1 = new Point(2, 3);
        Point o2 = new Point(3, 2);

        ts.add(o1);
        ts.add(o2);
        ts.add(o3);

        System.out.println(ts);
    }
}



    



