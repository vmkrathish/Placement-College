import java.util.ArrayList;
import java.util.List;

class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    String roleDetails() {
        return "Role: General Staff";
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary, String specialization,
           double consultationFee, int patientsSeen) {
        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = Math.max(0, patientsSeen);
    }

    @Override
    double calculatePay() {
        // Base salary + (consultation fee * patients seen)
        return salary + (consultationFee * patientsSeen);
    }

    @Override
    String roleDetails() {
        return String.format("Doctor (%s) | Fee: %.2f x %d patients",
                specialization, consultationFee, patientsSeen);
    }
}

class Nurse extends Staff {
    String shift; // e.g., "Day", "Evening", "Night"
    int wardNumber;
    double nightShiftAllowance;

    Nurse(int id, String name, double salary, String shift,
          int wardNumber, double nightShiftAllowance) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
        this.nightShiftAllowance = nightShiftAllowance;
    }

    @Override
    double calculatePay() {
        // Adds night-shift allowance when working the "Night" shift
        if ("Night".equalsIgnoreCase(shift)) {
            return salary + nightShiftAllowance;
        }
        return salary;
    }

    @Override
    String roleDetails() {
        return String.format("Nurse | Ward: %d | Shift: %s", wardNumber, shift);
    }
}

class Technician extends Staff {
    String labName;
    int certifications;
    double bonusPerCertification;

    Technician(int id, String name, double salary, String labName,
               int certifications, double bonusPerCertification) {
        super(id, name, salary);
        this.labName = labName;
        this.certifications = Math.max(0, certifications);
        this.bonusPerCertification = bonusPerCertification;
    }

    @Override
    double calculatePay() {
        // Base salary + bonus for each certification held
        return salary + (certifications * bonusPerCertification);
    }

    @Override
    String roleDetails() {
        return String.format("Technician (%s) | Certifications: %d", labName, certifications);
    }
}

public class HospitalPayrollSystem {
    public static void main(String[] args) {
        List<Staff> staffList = new ArrayList<>();

        staffList.add(new Doctor(101, "Dr. Priya Nair", 80000.0, "Cardiology", 1200.0, 25));
        staffList.add(new Nurse(102, "Kavitha R", 40000.0, "Night", 4, 6000.0));
        staffList.add(new Nurse(103, "Arjun M", 40000.0, "Day", 2, 6000.0));
        staffList.add(new Technician(104, "Deepak S", 38000.0, "Pathology Lab", 3, 2500.0));

        System.out.println("=== HOSPITAL PAYROLL REPORT ===");
        double totalPayroll = 0.0;

        for (Staff member : staffList) {
            double totalPay = member.calculatePay();
            totalPayroll += totalPay;

            System.out.printf("ID: %d | Name: %-15s | %s%n",
                    member.id, member.name, member.roleDetails());
            System.out.printf("   Base Salary: %.2f | Total Pay: %.2f%n",
                    member.salary, totalPay);
            System.out.println("--------------------------------------------------");
        }

        System.out.printf("Total Hospital Payroll: %.2f%n", totalPayroll);
    }
}