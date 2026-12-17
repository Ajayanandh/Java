import java.util.Scanner;
class Customer {
    private int customerId, cartProductCount;
    private String name;
    private static int totalProductsAcrossCarts = 0;
    Customer(int id, String name) { customerId = id; this.name = name; cartProductCount = 0; }
    void addProducts(int quantity) {
        if (quantity > 0) { cartProductCount += quantity; totalProductsAcrossCarts += quantity; }
    }
    void displayCart() {
        System.out.println("Customer ID: " + customerId + ", Name: " + name
                + ", Products in cart: " + cartProductCount);
    }
    static int getTotalProductsAcrossCarts() { return totalProductsAcrossCarts; }
}
public class Q5OnlineShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); Customer[] customers = new Customer[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter customer ID and name: ");
            customers[i] = new Customer(sc.nextInt(), sc.next());
            System.out.print("Products to add: "); customers[i].addProducts(sc.nextInt());
        }
        for (Customer c : customers) c.displayCart();
        System.out.println("Total products across all carts: " + Customer.getTotalProductsAcrossCarts());
        sc.close();
    }
}
