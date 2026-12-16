import java.util.Scanner;

class Employee {
    protected int id;
    protected String name;
    protected double basicSalary;

    Employee() { this(0, "Not provided", 0.0); }
    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic salary: " + basicSalary);
    }
}

class Manager extends Employee {
    private double bonusPercentage;
    private int teamSize;

    Manager() { super(); }
    Manager(int id, String name, double basicSalary, double bonusPercentage, int teamSize) {
        super(id, name, basicSalary);
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    double totalSalary() {
        return basicSalary + (basicSalary * bonusPercentage / 100.0);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Bonus percentage: " + bonusPercentage + "%");
        System.out.println("Team size: " + teamSize);
        System.out.println("Total salary: " + totalSalary());
    }

    void updateDetails(int id, String name, double salary, double bonus, int team) {
        this.id = id;
        this.name = name;
        this.basicSalary = salary;
        this.bonusPercentage = bonus;
        this.teamSize = team;
    }
}

public class Q1EmployeePayroll {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter full manager details (id name basicSalary bonusPercentage teamSize):");
        Manager full = new Manager(sc.nextInt(), sc.next(), sc.nextDouble(), sc.nextDouble(), sc.nextInt());

        Manager pending = new Manager();
        System.out.println("\\nFull manager:");
        full.display();

        System.out.println("\\nPlaceholder manager before details arrive:");
        pending.display();

        System.out.println("\\nEnter details for placeholder manager (id name basicSalary bonusPercentage teamSize):");
        pending.updateDetails(sc.nextInt(), sc.next(), sc.nextDouble(), sc.nextDouble(), sc.nextInt());
        System.out.println("\\nPlaceholder manager after update:");
        pending.display();
        sc.close();
    }
}
