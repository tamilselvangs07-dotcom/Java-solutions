public class EmployeeManagement {
    public static void main(String[] args) {
        Employee e1 = new Employee("Arjun", 45000);
        Employee e2 = new Employee("Priya", 52000);
        Employee e3 = new Employee("Karthik", 48000);
        Employee e4 = new Employee("Meera", 60000);
        Employee e5 = new Employee("Vikram", 55000);

        System.out.println("--- Employee Details ---");
        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
        e4.displayDetails();
        e5.displayDetails();

        System.out.println();
        Employee.displayTotalEmployees();
    }
}