import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String toString() {
        return "USN: " + usn + ", Name: " + name + ", Branch: " + branch + ", CGPA: " + cgpa;
    }
}

public class PlacementSystem {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Register student");
            System.out.println("2. Search by USN");
            System.out.println("3. Remove student");
            System.out.println("4. Display all students");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();
                    if (map.containsKey(usn)) {
                        System.out.println("Student already registered.");
                        break;
                    }
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();
                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();
                    Student st = new Student(usn, name, branch, cgpa);
                    list.add(st);
                    map.put(usn, st);
                    System.out.println("Student registered successfully.");
                    break;
                case 2:
                    System.out.print("Enter USN to search: ");
                    String key = sc.nextLine();
                    if (map.containsKey(key))
                        System.out.println(map.get(key));
                    else
                        System.out.println("Student not found.");
                    break;
                case 3:
                    System.out.print("Enter USN to remove: ");
                    String rem = sc.nextLine();
                    if (map.containsKey(rem)) {
                        list.remove(map.get(rem));
                        map.remove(rem);
                        System.out.println("Student record removed.");
                    } else
                        System.out.println("Student not found.");
                    break;
                case 4:
                    if (list.isEmpty())
                        System.out.println("No students registered.");
                    else {
                        Iterator<Student> it = list.iterator();
                        while (it.hasNext())
                            System.out.println(it.next());
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);
        sc.close();
        
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}