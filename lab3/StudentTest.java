import java.util.Scanner;

class Student {
    int USN;
    String Name;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        USN = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        Name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
    }
}

class StudentTest {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println("Enter details of Student 1:");
        s1.accept();

        System.out.println("\nEnter details of Student 2:");
        s2.accept();

        System.out.println("\nStudent Details:");

        System.out.println("\nStudent 1:");
        s1.display();

        System.out.println("\nStudent 2:");
        s2.display();
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}