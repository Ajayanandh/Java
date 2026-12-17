import java.util.Scanner;
class Student {
    private int studentId;
    private String name;
    private static int totalRegistrations = 0;
    Student(int studentId, String name) {
        this.studentId = studentId; this.name = name; totalRegistrations++;
    }
    void display() { System.out.println("Student ID: " + studentId + ", Name: " + name); }
    static int getTotalRegistrations() { return totalRegistrations; }
}
public class Q1UniversityStudentRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[4];
        for (int i = 0; i < 4; i++) {
            System.out.print("Enter student ID and name: ");
            students[i] = new Student(sc.nextInt(), sc.next());
        }
        for (Student s : students) s.display();
        System.out.println("Total registrations: " + Student.getTotalRegistrations());
        sc.close();
    }
}
