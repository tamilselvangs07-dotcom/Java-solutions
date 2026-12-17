class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;
    String department;

    Student(String name, int age, int rollNumber, String department) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.department = department;
    }

    void display() {
        super.display();
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;

    GraduateStudent(String name, int age, int rollNumber,
                    String department, double cgpa, String thesisTitle) {
        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis title: " + thesisTitle);

        if (cgpa >= 8.5) {
            System.out.println("Result: Distinction");
        } else if (cgpa >= 7) {
            System.out.println("Result: First Class");
        } else {
            System.out.println("Result: Pass");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        GraduateStudent student1 =
                new GraduateStudent("Asha", 23, 101, "Computer Science",
                                    9.1, "Artificial Intelligence");

        GraduateStudent student2 =
                new GraduateStudent("Ravi", 24, 102, "Physics",
                                    7.5, "Quantum Materials");

        GraduateStudent student3 =
                new GraduateStudent("Mina", 22, 103, "Biology",
                                    6.4, "Marine Ecosystems");

        System.out.println("Student 1:");
        student1.display();

        System.out.println("\nStudent 2:");
        student2.display();

        System.out.println("\nStudent 3:");
        student3.display();
    }
}