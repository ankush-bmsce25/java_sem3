import java.util.Scanner;

class InsufficientAttendanceException extends Exception {
    InsufficientAttendanceException(String msg) {
        super(msg);
    }
}

public class AttendanceTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();

        try {
            if (attendance < 75) {
                throw new InsufficientAttendanceException("Insufficient Attendance");
            }

            System.out.println("Student is eligible for examination.");
        } catch (InsufficientAttendanceException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
