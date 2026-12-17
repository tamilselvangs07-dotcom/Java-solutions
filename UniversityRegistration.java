class Stud {
    int studentId;
    String name;
    static int totalRegistrations = 0;

    Stud(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        totalRegistrations++;
    }

    void displayDetails() {
        System.out.println("Student ID: " + studentId + ", Name: " + name);
    }

    static int getTotalRegistrations() {
        return totalRegistrations;
    }
}

public class UniversityRegistration {
    public static void main(String[] args) {
        Stud s1 = new Stud(101, "Arjun");
        Stud s2 = new Stud(102, "Priya");
        Stud s3 = new Stud(103, "Karthik");
        Stud s4 = new Stud(104, "Meera");

        System.out.println("Registered Students");
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
        s4.displayDetails();

        System.out.println("\nTotal Registered Students: " + Stud.getTotalRegistrations());
    }
}