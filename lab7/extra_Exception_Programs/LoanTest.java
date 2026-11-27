import java.util.Scanner;

class LowSalaryException extends Exception {
    LowSalaryException(String msg) {
        super(msg);
    }
}

public class LoanTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter monthly salary: ");
        double salary = sc.nextDouble();

        try {
            if (salary < 15000) {
                throw new LowSalaryException("Loan Application Rejected!");
            }

            System.out.println("Loan Application Accepted!");
        } catch (LowSalaryException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
