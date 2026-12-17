class Employee {
    int id;
    String name;
    double basicSalary;

    void displayEmployeeDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    void displayManagerDetails() {
        displayEmployeeDetails();

        double bonus = basicSalary * bonusPercentage / 100;
        double totalSalary = basicSalary + bonus;

        System.out.println("Bonus percentage: " + bonusPercentage + "%");
        System.out.println("Team size: " + teamSize);
        System.out.println("Total salary: " + totalSalary);
    }
}

public class Main {
    public static void main(String[] args) {
        // Manager with full details
        Manager manager1 = new Manager();
        manager1.id = 101;
        manager1.name = "Anita";
        manager1.basicSalary = 50000;
        manager1.bonusPercentage = 10;
        manager1.teamSize = 5;

        System.out.println("Manager with details:");
        manager1.displayManagerDetails();

        // Manager registered with no details yet
        Manager manager2 = new Manager();

        System.out.println("\nManager with no details yet:");
        manager2.displayManagerDetails();
    }
}