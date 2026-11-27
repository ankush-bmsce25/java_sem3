import java.util.*;
 
class incorrectSeatError extends Exception {
    public incorrectSeatError(String message) {
        super(message);
    }
}
 
class seatAlreadyBookedError extends Exception {
    public seatAlreadyBookedError(String message) {
        super(message);
    }
}
 
class Reservation {
    int total_seats = 10;
    boolean seats[] = new boolean[total_seats + 1];
 
    void book(int n) throws incorrectSeatError, seatAlreadyBookedError {
        if (n < 1 || n > total_seats)
            throw new incorrectSeatError("Please choose a correct seat number within (1 - " + total_seats + ")");
        if (seats[n])
            throw new seatAlreadyBookedError("The selected seat is already booked");
        seats[n] = true;
        System.out.println("Seat no " + n + " booked successfully");
    }
 
    void display() {
        System.out.print("Available seats :- ");
        for (int i = 1; i <= total_seats; i++) {
            if (!seats[i])
                System.out.print(i + " ");
        }
        System.out.println();
    }
}
 
class Railway {
    public static void main(String[] args) {
        Reservation r = new Reservation();
        Scanner sc = new Scanner(System.in);
        String choice;
 
        do {
            System.out.println("---Railway reservation system---");
            r.display();
            System.out.print("Enter the seat number :- ");
            try {
                int seatno = sc.nextInt();
                r.book(seatno);
            }
            catch (InputMismatchException e) {
                System.out.println("Error : enter a number");
            }
            catch (incorrectSeatError e) {
                System.out.println(e.getMessage());
            }
            catch (seatAlreadyBookedError e) {
                System.out.println(e.getMessage());
            }
            finally {
                System.out.println("Transaction ended!!");
            }
 
            sc.nextLine();   // throw away the leftover Enter / wrong input
            System.out.print("\nDo you want to book another seat (yes/no) :- ");
            choice = sc.nextLine().trim().toLowerCase();
 
        } while (!(choice.equals("no") || choice.equals("n")));
 
        System.out.println("\n\nBy Ankush Shenoy - 1WA25CS037");
        sc.close();
    }
}
