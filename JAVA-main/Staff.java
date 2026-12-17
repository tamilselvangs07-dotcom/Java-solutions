import java.util.ArrayList;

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

    void printPay() {
        System.out.println(name + " - Pay: " + calculatePay());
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
        this.patientsSeen = patientsSeen;
    }

    double calculatePay() {
        return salary + consultationFee * patientsSeen;
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;
    double nightAllowance;

    Nurse(int id, String name, double salary, String shift,
          int wardNumber, double nightAllowance) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
        this.nightAllowance = nightAllowance;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("night")) {
            return salary + nightAllowance;
        }
        return salary;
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
        this.certifications = certifications;
        this.bonusPerCertification = bonusPerCertification;
    }

    double calculatePay() {
        return salary + certifications * bonusPerCertification;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Staff> staffList = new ArrayList<>();

        staffList.add(new Doctor(
                1, "Dr. Meera", 50000, "Cardiology", 500, 20));

        staffList.add(new Nurse(
                2, "Anu", 30000, "Night", 4, 3000));

        staffList.add(new Technician(
                3, "Ravi", 35000, "Pathology", 3, 1000));

        System.out.println("Hospital Payroll Report");

        for (Staff staff : staffList) {
            staff.printPay();
        }
    }
}