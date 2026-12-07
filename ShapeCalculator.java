
class Shape {

    double area() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeCalculator {
    public static void main(String[] args) {

        Shape s;

        s = new Circle(5);
        System.out.printf("Circle Area: %.2f%n", s.area());

        s = new Rectangle(10, 5);
        System.out.printf("Rectangle Area: %.2f%n", s.area());

        s = new Triangle(8, 6);
        System.out.printf("Triangle Area: %.2f%n", s.area());
    }
}
