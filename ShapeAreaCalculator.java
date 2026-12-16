import java.util.ArrayList;
import java.util.List;

abstract class Shape {
    String name;

    // Require a meaningful name; subclasses cannot create an unnamed/empty base Shape.
    Shape(String name) {
        this.name = name;
    }

    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double width;
    double height;

    Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }
}

class Triangle extends Shape {
    double base;
    double height;

    Triangle(String name, double base, double height) {
        super(name);
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeAreaCalculator {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle("Circle", 5.0));
        shapes.add(new Rectangle("Rectangle", 8.0, 4.0));
        shapes.add(new Triangle("Triangle", 10.0, 6.0));

        Shape largest = null;

        for (Shape s : shapes) {
            double currentArea = s.area();
            System.out.printf("%s Area: %.2f%n", s.name, currentArea);

            if (largest == null || currentArea > largest.area()) {
                largest = s;
            }
        }

        if (largest != null) {
            System.out.printf("Largest Shape: %s (Area: %.2f)%n", largest.name, largest.area());
        }
    }
}