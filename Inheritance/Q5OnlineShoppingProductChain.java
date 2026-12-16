import java.util.Scanner;

class Product {
    protected int id;
    protected String name;
    protected double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price; // Product contributes the original price.
    }
}

class ElectronicProduct extends Product {
    protected int warrantyMonths;
    protected String brand;

    ElectronicProduct(int id, String name, double price, int warrantyMonths, String brand) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    @Override
    double finalPrice() {
        return super.finalPrice() * 1.18; // Adds 18% GST to Product's price.
    }
}

class Smartphone extends ElectronicProduct {
    private int ram;
    private int storage;
    private int battery;
    private double exchangeDiscount;

    Smartphone(int id, String name, double price, int warrantyMonths, String brand,
               int ram, int storage, int battery, double exchangeDiscount) {
        super(id, name, price, warrantyMonths, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    @Override
    double finalPrice() {
        return super.finalPrice() - exchangeDiscount; // Subtracts flat exchange discount after GST.
    }

    void display() {
        System.out.println("Product: " + name + " (" + id + ")");
        System.out.println("Brand: " + brand + ", warranty: " + warrantyMonths + " months");
        System.out.println("RAM: " + ram + " GB, storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Final price: " + finalPrice());
    }
}

public class Q5OnlineShoppingProductChain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter id, name, price, warranty months, brand, RAM, storage, battery, exchange discount: ");
        Smartphone phone = new Smartphone(sc.nextInt(), sc.next(), sc.nextDouble(),
                sc.nextInt(), sc.next(), sc.nextInt(), sc.nextInt(), sc.nextInt(), sc.nextDouble());
        phone.display();
        sc.close();
    }
}

/*
Product returns the original price.
ElectronicProduct calls Product's finalPrice() and adds 18% GST.
Smartphone calls ElectronicProduct's finalPrice() and subtracts the
flat exchange discount. Thus each inheritance level contributes.
*/
