class TypeConversion {
    public static void main(String[] args) {

        // Implicit widening conversion
        int a = 100;
        long b = a;
        double c = b;

        System.out.println("Original int: " + a);
        System.out.println("Converted to long: " + b);
        System.out.println("Converted to double: " + c);
        double x = 99.99;
        int y = (int) x;

        System.out.println("Original double: " + x);
        System.out.println("Converted to int: " + y);
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}