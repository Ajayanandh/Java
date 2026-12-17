import java.util.Scanner;
class Consumer {
    private int consumerNumber;
    private double unitsConsumed;
    private static double pricePerUnit = 5.50;
    Consumer(int number, double units) { consumerNumber = number; unitsConsumed = units; }
    static void setPricePerUnit(double rate) {
        if (rate >= 0) pricePerUnit = rate; else System.out.println("Rate cannot be negative.");
    }
    static double calculateBill(double units) { return units * pricePerUnit; }
    void displayBill() {
        System.out.println("Consumer: " + consumerNumber + ", Units: " + unitsConsumed
                + ", Bill: Rs. " + calculateBill(unitsConsumed));
    }
}
public class Q6ElectricityBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("First consumer number and units: ");
        Consumer a = new Consumer(sc.nextInt(), sc.nextDouble());
        System.out.print("Second consumer number and units: ");
        Consumer b = new Consumer(sc.nextInt(), sc.nextDouble());
        System.out.println("Bills at initial rate Rs. 5.50:"); a.displayBill(); b.displayBill();
        System.out.print("Enter revised price per unit: "); Consumer.setPricePerUnit(sc.nextDouble());
        System.out.println("Bills at revised rate:"); a.displayBill(); b.displayBill();
        System.out.print("Enter units for static bill calculation: ");
        System.out.println("Bill: Rs. " + Consumer.calculateBill(sc.nextDouble())); sc.close();
    }
}
