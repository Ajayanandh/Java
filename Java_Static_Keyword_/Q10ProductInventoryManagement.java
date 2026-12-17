import java.util.Scanner;
class Product {
    private int productId;
    private String name;
    private double price;
    private static double taxPercentage = 18.0;
    static { System.out.println("Inventory system initialized. Initial tax: 18%"); }
    Product(int id, String name, double price) { productId = id; this.name = name; this.price = price; }
    static void setTaxPercentage(double tax) {
        if (tax >= 0) taxPercentage = tax; else System.out.println("Tax cannot be negative.");
    }
    static double calculateFinalPrice(double price) { return price + price * taxPercentage / 100.0; }
    void display() {
        System.out.println("ID: " + productId + ", Name: " + name + ", Base price: " + price
                + ", Final price: " + calculateFinalPrice(price));
    }
}
public class Q10ProductInventoryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); Product[] products = new Product[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter product ID, name and price: ");
            products[i] = new Product(sc.nextInt(), sc.next(), sc.nextDouble());
        }
        System.out.println("Prices with initial tax:");
        for (Product p : products) p.display();
        System.out.print("Enter revised tax percentage: "); Product.setTaxPercentage(sc.nextDouble());
        System.out.println("Prices after tax revision:");
        for (Product p : products) p.display();
        System.out.print("Enter base price for static calculation: ");
        System.out.println("Final price: " + Product.calculateFinalPrice(sc.nextDouble())); sc.close();
    }
}
