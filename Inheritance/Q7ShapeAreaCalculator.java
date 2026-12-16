import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class Shape {
    protected String name;

    Shape(String name) {
        this.name = name;
    }

    abstract double area(); // Every concrete shape must define its own area.
    void display() {
        System.out.println(name + " area: " + area());
    }
}

class Circle extends Shape {
    private double radius;
    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }
    @Override
    double area() { return Math.PI * radius * radius; }
}

class Rectangle extends Shape {
    private double length, width;
    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }
    @Override
    double area() { return length * width; }
}

class Triangle extends Shape {
    private double base, height;
    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }
    @Override
    double area() { return 0.5 * base * height; }
}

public class Q7ShapeAreaCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter circle radius: ");
        double radius = sc.nextDouble();
        System.out.print("Enter rectangle length and width: ");
        double length = sc.nextDouble(), width = sc.nextDouble();
        System.out.print("Enter triangle base and height: ");
        double base = sc.nextDouble(), height = sc.nextDouble();

        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(radius));
        shapes.add(new Rectangle(length, width));
        shapes.add(new Triangle(base, height));

        Shape largest = shapes.get(0);
        for (Shape shape : shapes) {
            shape.display(); // Runtime polymorphism; no type checks are needed.
            if (shape.area() > largest.area()) largest = shape;
        }
        System.out.println("Largest area belongs to: " + largest.name +
                " (" + largest.area() + ")");
        sc.close();
    }
}

/*
Shape should be abstract because a generic Shape has no single meaningful
area formula. Only concrete shapes with sufficient dimensions are created.
*/
