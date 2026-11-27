
interface ParkingCharge {
    double calculateCharge();

    void displayParkingDetails();
}

abstract class VehicleParking implements ParkingCharge {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String number, String type, int hours) {
        vehicleNumber = number;
        vehicleType = type;
        parkingHours = hours;
    }

    void display() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Parking Charge: Rs. " + calculateCharge());
        System.out.println();
    }
}

class TwoWheeler extends VehicleParking {

    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {
            return (2 * 20) + ((parkingHours - 2) * 10);
        }
    }

    public void displayParkingDetails() {
        display();
    }
}

class FourWheeler extends VehicleParking {

    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {
            return (2 * 50) + ((parkingHours - 2) * 30);
        }
    }

    public void displayParkingDetails() {
        display();
    }
}

class Park {
    public static void main(String[] args) {

        // Runtime polymorphism
        ParkingCharge p;

        p = new TwoWheeler("KA01AB1234", 4);
        System.out.println("Two Wheeler Parking Details:");
        p.displayParkingDetails();

        p = new FourWheeler("KA02CD5678", 5);
        System.out.println("Four Wheeler Parking Details:");
        p.displayParkingDetails();
        System.out.println("\nAnkush shenoy - 1WA25CS037");
    }
}
