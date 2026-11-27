import java.util.Scanner;

class UnderAgeException extends Exception {
    UnderAgeException(String msg) {
        super(msg);
    }
}

public class LicenceTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter applicant's age: ");
        int age = sc.nextInt();

        try {
            if (age < 18) {
                throw new UnderAgeException("Not Eligible for Driving Licence");
            }

            System.out.println("Eligible for Driving Licence");
        } catch (UnderAgeException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
