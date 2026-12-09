import java.util.LinkedList;
import java.util.Scanner;

public class BusRoute {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.print("\n1. Add at beginning");
            System.out.print("\t2. Add at end");
            System.out.println("\t3. Add at position");
            System.out.print("4. Remove by name  ");
            System.out.println("\t5. Remove by position");
            System.out.println("6. Search stop");
            System.out.println("7. Display route");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter stop name: ");
                    route.addFirst(sc.nextLine());
                    System.out.println("Stop added at the beginning.");
                    break;
                case 2:
                    System.out.print("Enter stop name: ");
                    route.addLast(sc.nextLine());
                    System.out.println("Stop added at the end.");
                    break;
                case 3:
                    System.out.print("Enter position (starting from 0): ");
                    int pos = sc.nextInt();
                    sc.nextLine();
                    if (pos < 0 || pos > route.size()) {
                        System.out.println("Invalid position.");
                    } else {
                        System.out.print("Enter stop name: ");
                        route.add(pos, sc.nextLine());
                        System.out.println("Stop added at position " + pos);
                    }
                    break;
                case 4:
                    System.out.print("Enter stop name to remove: ");
                    String name = sc.nextLine();
                    if (route.remove(name))
                        System.out.println("Stop removed.");
                    else
                        System.out.println("Stop not found.");
                    break;
                case 5:
                    System.out.print("Enter position to remove: ");
                    int p = sc.nextInt();
                    sc.nextLine();
                    if (p < 0 || p >= route.size())
                        System.out.println("Invalid position.");
                    else {
                        route.remove(p);
                        System.out.println("Stop removed.");
                    }
                    break;
                case 6:
                    System.out.print("Enter stop name to search: ");
                    String s = sc.nextLine();
                    int index = route.indexOf(s);
                    if (index != -1)
                        System.out.println("Stop found at position " + index);
                    else
                        System.out.println("Stop not found.");
                    break;
                case 7:
                    if (route.isEmpty())
                        System.out.println("Route is empty.");
                    else {
                        System.out.println("Bus Route:");
                        for (String stop : route)
                            System.out.print(stop + " -> ");
                        System.out.println("End");
                    }
                    break;
                case 8:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 8);
        sc.close();
        
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}