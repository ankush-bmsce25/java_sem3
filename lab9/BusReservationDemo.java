class BusReservation {
    private boolean booked = false;
    private String bookedBy = "Nobody";

    void bookUnsafe(String name) {
        if (!booked) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
            booked = true;
            bookedBy = name;
            System.out.println(name + " got the seat");
        } else {
            System.out.println(name + " - seat already booked");
        }
    }

    synchronized void bookSafe(String name) {
        if (!booked) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
            booked = true;
            bookedBy = name;
            System.out.println(name + " got the seat");
        } else {
            System.out.println(name + " - seat already booked");
        }
    }

    String getBookedBy() {
        return bookedBy;
    }
}

class Customer extends Thread {
    private BusReservation bus;
    private String name;
    private boolean safe;

    Customer(BusReservation bus, String name, boolean safe) {
        this.bus = bus;
        this.name = name;
        this.safe = safe;
    }

    public void run() {
        if (safe) {
            bus.bookSafe(name);
        } else {
            bus.bookUnsafe(name);
        }
    }
}

public class BusReservationDemo {
    static void runRound(boolean safe) throws InterruptedException {
        BusReservation bus = new BusReservation();
        Customer c1 = new Customer(bus, "Customer 1", safe);
        Customer c2 = new Customer(bus, "Customer 2", safe);
        Customer c3 = new Customer(bus, "Customer 3", safe);

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("Final owner of seat: " + bus.getBookedBy());
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Without synchronization ---");
        runRound(false);

        System.out.println();

        System.out.println("--- With synchronization ---");
        runRound(true);
        
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}