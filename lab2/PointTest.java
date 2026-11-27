class Point {
    int x, y;

    Point(int px, int py) {      // parameterized constructor
        x = px;
        y = py;
    }

    Point(Point src) {           // copy constructor
        x = src.x;
        y = src.y;
    }
}

public class PointTest {
    public static void main(String[] args) {
        Point p1 = new Point(3, 4);
        Point p2 = new Point(p1);
        System.out.println(p2.x + ", " + p2.y);

        p2.x = 10;                               // part (c)
        System.out.println("p1.x = " + p1.x);
        System.out.println("p2.x = " + p2.x);
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}