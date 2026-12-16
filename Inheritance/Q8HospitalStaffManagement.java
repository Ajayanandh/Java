import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class Staff {
    protected int id;
    protected String name;
    protected double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    abstract double calculatePay();
    void payrollLine() {
        System.out.println(id + " | " + name + " | Pay: " + calculatePay());
    }
}

class Doctor extends Staff {
    private String specialization;
    private double consultationFee;
    private int patientsSeen;

    Doctor(int id, String name, double salary, String specialization,
           double consultationFee, int patientsSeen) {
        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    @Override
    double calculatePay() { return salary + consultationFee * patientsSeen; }
}

class Nurse extends Staff {
    private String shift;
    private int wardNumber;
    private double nightAllowance;

    Nurse(int id, String name, double salary, String shift, int wardNumber, double nightAllowance) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
        this.nightAllowance = nightAllowance;
    }

    @Override
    double calculatePay() {
        return salary + (shift.equalsIgnoreCase("night") ? nightAllowance : 0);
    }
}

class Technician extends Staff {
    private String labName;
    private int certifications;
    private double bonusPerCertification;

    Technician(int id, String name, double salary, String labName,
               int certifications, double bonusPerCertification) {
        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
        this.bonusPerCertification = bonusPerCertification;
    }

    @Override
    double calculatePay() { return salary + certifications * bonusPerCertification; }
}

public class Q8HospitalStaffManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Staff> staff = new ArrayList<>();

        System.out.println("Enter Doctor: id name salary specialization fee patientsSeen");
        staff.add(new Doctor(sc.nextInt(), sc.next(), sc.nextDouble(), sc.next(),
                sc.nextDouble(), sc.nextInt()));

        System.out.println("Enter Nurse: id name salary shift wardNumber nightAllowance");
        staff.add(new Nurse(sc.nextInt(), sc.next(), sc.nextDouble(), sc.next(),
                sc.nextInt(), sc.nextDouble()));

        System.out.println("Enter Technician: id name salary labName certifications bonusPerCertification");
        staff.add(new Technician(sc.nextInt(), sc.next(), sc.nextDouble(), sc.next(),
                sc.nextInt(), sc.nextDouble()));

        System.out.println("\\n--- Hospital Payroll Report ---");
        for (Staff member : staff) member.payrollLine();
        sc.close();
    }
}
