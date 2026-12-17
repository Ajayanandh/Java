import java.util.Scanner;
class Vehicle {
    private String registrationNumber, vehicleType;
    private static int totalVehicles = 0;
    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber; this.vehicleType = vehicleType; totalVehicles++;
    }
    void display() { System.out.println("Registration: " + registrationNumber + ", Type: " + vehicleType); }
    static int getTotalVehicles() { return totalVehicles; }
    static boolean sameCategory(Vehicle a, Vehicle b) {
        return a != null && b != null && a.vehicleType.equalsIgnoreCase(b.vehicleType);
    }
}
public class Q7VehicleRentalManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); Vehicle[] v = new Vehicle[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter registration number and vehicle type: ");
            v[i] = new Vehicle(sc.next(), sc.next());
        }
        for (Vehicle x : v) x.display();
        System.out.println("Total registered vehicles: " + Vehicle.getTotalVehicles());
        System.out.println("First and second same category? " + Vehicle.sameCategory(v[0], v[1]));
        sc.close();
    }
}
