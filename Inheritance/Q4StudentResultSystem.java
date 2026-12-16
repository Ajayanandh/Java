import java.util.Scanner;

class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    protected int rollNumber;
    protected String department;

    Student(String name, int age, int rollNumber, String department) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.department = department;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    private double cgpa;
    private String thesisTitle;

    GraduateStudent(String name, int age, int rollNumber, String department,
                    double cgpa, String thesisTitle) {
        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String getResult() {
        if (cgpa >= 8.5) return "Distinction";
        if (cgpa >= 7.0) return "First Class";
        return "Pass";
    }

    @Override
    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis: " + thesisTitle);
        System.out.println("Result: " + getResult());
    }
}

public class Q4StudentResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GraduateStudent[] students = new GraduateStudent[3];

        for (int i = 0; i < students.length; i++) {
            System.out.println("\\nEnter name age rollNumber department CGPA thesisTitle:");
            students[i] = new GraduateStudent(sc.next(), sc.nextInt(), sc.nextInt(),
                    sc.next(), sc.nextDouble(), sc.next());
        }

        for (int i = 0; i < students.length; i++) {
            System.out.println("\\n--- Student " + (i + 1) + " ---");
            students[i].display();
        }
        sc.close();
    }
}
