class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution built");
    }

    void cleanUp() {
        System.out.println("Institution cleaned up");
    }
}

class College extends Institution {
    String universityName;
    int numberOfDepartments;

    College(String name, String location, String universityName,
            int numberOfDepartments) {
        super(name, location);
        this.universityName = universityName;
        this.numberOfDepartments = numberOfDepartments;
        System.out.println("College built");
    }

    void cleanUp() {
        System.out.println("College cleaned up");
        super.cleanUp();
    }
}

class Department extends College {
    String departmentName;
    String hod;

    Department(String name, String location, String universityName,
               int numberOfDepartments, String departmentName, String hod) {
        super(name, location, universityName, numberOfDepartments);
        this.departmentName = departmentName;
        this.hod = hod;
        System.out.println("Department built");
    }

    void cleanUp() {
        System.out.println("Department cleaned up");
        super.cleanUp();
    }
}

public class Main {
    public static void main(String[] args) {
        Department department = new Department(
                "ABC Institution",
                "Delhi",
                "XYZ University",
                10,
                "Computer Science",
                "Dr. Sharma"
        );

        System.out.println("\nCleaning up:");
        department.cleanUp();
    }
}