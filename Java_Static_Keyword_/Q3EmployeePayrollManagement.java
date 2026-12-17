import java.util.Scanner;
class Employee {
    private int employeeId;
    private String name;
    private double salary;
    private static int nextEmployeeId = 1001, totalEmployees = 0;
    Employee(String name, double salary) {
        employeeId = nextEmployeeId++; this.name = name; this.salary = salary; totalEmployees++;
    }
    void display() { System.out.println("ID: " + employeeId + ", Name: " + name + ", Salary: " + salary); }
    static int getTotalEmployees() { return totalEmployees; }
}
public class Q3EmployeePayrollManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); Employee[] employees = new Employee[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter employee name and salary: ");
            employees[i] = new Employee(sc.next(), sc.nextDouble());
        }
        for (Employee e : employees) e.display();
        System.out.println("Total employees: " + Employee.getTotalEmployees()); sc.close();
    }
}
