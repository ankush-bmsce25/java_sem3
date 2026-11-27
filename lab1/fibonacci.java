class Fibonacci {
    public static void main(String[] args) {
        int n = 7;
        int a = 0, b = 1;
        int count = 0;
        System.out.print("Fibonacci series :- ");
        while (count < n) {
            System.out.print(a + " ");

            int next = a + b;
            a = b;
            b = next;

            count++;
        }
        System.out.println("\n\nAnkush shenoy - 1WA25CS037");
    }
}