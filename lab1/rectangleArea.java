class Rectangle {
    double length;
    double breadth;

    Rectangle(double l,double b){
        length=l;
        breadth=b;
    }

    double calcArea() {
        return length * breadth;
    }
}

class Main {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10,20);
        double area = r.calcArea();
        System.out.println("Length = "+r.length+" Breadth = "+r.breadth+"\nArea of rectangle: " + area);
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}