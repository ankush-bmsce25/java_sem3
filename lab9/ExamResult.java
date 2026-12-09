import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn;
    String name;
    Integer marks;
    Result status;

    Student(String usn, String name, int m) {
        this.usn = usn;
        this.name = name;
        this.marks = m;
        calculateResult();
    }

    void calculateResult() {
        int m = marks;
        if (m == -1) {
            status = Result.ABSENT;
        } else if (m >= 40) {
            status = Result.PASS;
        } else {
            status = Result.FAIL;
        }
    }

    void display() {
        System.out.println("USN    : " + usn);
        System.out.println("Name   : " + name);
        System.out.println("Marks  : " + marks);
        System.out.println("Result : " + status);
        System.out.println();
    }
}

public class ExamResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] list = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1));
            System.out.print("USN: ");
            String usn = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Marks (-1 for absent): ");
            int marks = sc.nextInt();
            sc.nextLine();

            list[i] = new Student(usn, name, marks);
        }

        System.out.println();
        System.out.println("----- Results -----");
        for (Student s : list) {
            s.display();
        }
	   System.out.println("Ankush Shenoy - 1WA25CS037");        
    }
}