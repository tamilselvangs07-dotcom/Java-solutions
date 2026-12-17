import java.util.ArrayList;

abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    // Each specific shape provides its own area calculation
    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double width;
    double height;

    Rectangle(double width, double height) {
        super("Rectangle");
        this.width = width;
        this.height = height;
    }

    double area() {
        return width * height;
    }
}

class Triangle extends Shape {
    double base;
    double height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(3));
        shapes.add(new Rectangle(4, 5));
        shapes.add(new Triangle(6, 4));

        Shape largestShape = shapes.get(0);

        for (Shape shape : shapes) {
            System.out.println(shape.name + " area: " + shape.area());

            if (shape.area() > largestShape.area()) {
                largestShape = shape;
            }
        }

        System.out.println("\nLargest shape: " + largestShape.name);
        System.out.println("Largest area: " + largestShape.area());
    }
}ss