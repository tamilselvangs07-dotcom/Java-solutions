public class Employee {
    int employeeId;
    String name;
    double salary;
    static int nextId = 1001;
    static int totalEmployees = 0;

    public Employee(String name, double salary) {
        this.employeeId = nextId++;
        this.name = name;
        this.salary = salary;
        totalEmployees++;
    }

    public void displayDetails() {
        System.out.println("ID: " + employeeId + ", Name: " + name + ", Salary: Rs. " + salary);
    }

    public static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }
}