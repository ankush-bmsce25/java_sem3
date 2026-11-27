import java.util.Scanner;

class LowMarksException extends Exception {
    LowMarksException(String msg) {
        super(msg);
    }
}

public class ExamTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter internal marks: ");
        int marks = sc.nextInt();

        try {
            if (marks < 40) {
                throw new LowMarksException("Not Eligible for Examination");
            }

            System.out.println("Eligible for Examination");
        } catch (LowMarksException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
