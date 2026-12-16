import java.util.Scanner;

class Institution {
    protected String name;
    protected String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution built");
    }

    void cleanup() {
        System.out.println("Institution cleaned up");
    }
}

class College extends Institution {
    protected String affiliatedUniversity;
    protected int departments;

    College(String name, String location, String affiliatedUniversity, int departments) {
        super(name, location);
        this.affiliatedUniversity = affiliatedUniversity;
        this.departments = departments;
        System.out.println("College built");
    }

    @Override
    void cleanup() {
        System.out.println("College cleaned up");
        super.cleanup();
    }
}

class Department extends College {
    private String departmentName;
    private String hod;

    Department(String name, String location, String university, int departments,
               String departmentName, String hod) {
        super(name, location, university, departments);
        this.departmentName = departmentName;
        this.hod = hod;
        System.out.println("Department built");
    }

    void display() {
        System.out.println(name + ", " + location + ", " + affiliatedUniversity);
        System.out.println("Departments: " + departments);
        System.out.println("Department: " + departmentName + ", HOD: " + hod);
    }

    @Override
    void cleanup() {
        System.out.println("Department cleaned up");
        super.cleanup();
    }
}

public class Q6UniversityHierarchy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter institution name, location, affiliated university, department count, department name and HOD: ");
        Department d = new Department(sc.next(), sc.next(), sc.next(),
                sc.nextInt(), sc.next(), sc.next());
        d.display();

        System.out.println("\\nCleanup sequence:");
        d.cleanup(); // Explicit cleanup is used; Java has no dependable destructor.
        sc.close();
    }
}

/*
Build order: Institution -> College -> Department.
Cleanup order: Department -> College -> Institution.
Cleanup is reversed so subclass-specific resources are released before
the resources or state they depend on in their parent classes.
Java does not guarantee destructor execution; cleanup() is called explicitly.
*/
