class Box {
    double width, height, depth;

    Box() {                                  // no values given
        width = 1.0;
        height = 1.0;
        depth = 1.0;
    }

    Box(double side) {                       // one value: a cube
        width = side;
        height = side;
        depth = side;
    }

    Box(double w, double h, double d) {      // three values
        width = w;
        height = h;
        depth = d;
    }

    double getVolume() {
        return width * height * depth;
    }
}

public class BoxTest {
    public static void main(String[] args) {
        Box b1 = new Box();
        Box b2 = new Box(4);
        Box b3 = new Box(2, 3, 5);

        System.out.println("Volume of b1 (default): " + b1.getVolume());
        System.out.println("Volume of b2 (cube, side 4): " + b2.getVolume());
        System.out.println("Volume of b3 (2 x 3 x 5): " + b3.getVolume());
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}