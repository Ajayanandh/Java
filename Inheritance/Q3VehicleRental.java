import java.util.Scanner;

class Vehicle {
    protected String registrationNumber;
    protected String brand;
    protected double rentPerDay;

    Vehicle() {
        this("Not assigned", "Not specified", 0.0);
    }

    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        System.out.println("Building Vehicle");
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    Vehicle(Vehicle other) {
        this(other.registrationNumber, other.brand, other.rentPerDay);
    }
}

class Car extends Vehicle {
    private int seats;
    private boolean ac;

    Car() {
        super();
        System.out.println("Building Car");
    }

    Car(String registrationNumber, String brand, double rentPerDay, int seats, boolean ac) {
        super(registrationNumber, brand, rentPerDay);
        System.out.println("Building Car");
        this.seats = seats;
        this.ac = ac;
    }

    Car(Car other) {
        super(other);
        System.out.println("Building copied Car");
        this.seats = other.seats;
        this.ac = other.ac;
    }

    double calculateRent(int days) {
        double amount = rentPerDay * days;
        return ac ? amount * 1.10 : amount;
    }

    void display(int days) {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Rent for " + days + " days: " + calculateRent(days));
    }
}

public class Q3VehicleRental {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter registration, brand, daily rent, seats and AC (true/false): ");
        Car full = new Car(sc.next(), sc.next(), sc.nextDouble(), sc.nextInt(), sc.nextBoolean());

        System.out.println("\\nCreating placeholder car:");
        Car placeholder = new Car();

        System.out.println("\\nCloning car for another branch:");
        Car branchCopy = new Car(full);

        System.out.print("\\nEnter rental days: ");
        int days = sc.nextInt();
        System.out.println("\\nOriginal car:");
        full.display(days);
        System.out.println("\\nPlaceholder car:");
        placeholder.display(days);
        System.out.println("\\nBranch copy:");
        branchCopy.display(days);
        sc.close();
    }
}

/*
When a Car is created, Vehicle's constructor runs first because Java
automatically calls the superclass constructor (super) before the
subclass constructor can initialize Car-specific fields.
*/
