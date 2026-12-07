
class Calculator {

    // Add two integers
    int add(int a, int b) {
        return a + b;
    }

    // Add three integers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Add two double values
    double add(double a, double b) {
        return a + b;
    }

    // Add two numbers with different data types
    double add(int a, double b) {
        return a + b;
    }

    // Multiply two integers
    int multiply(int a, int b) {
        return a * b;
    }

    // Multiply three integers
    int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // Multiply two double values
    double multiply(double a, double b) {
        return a * b;
    }

    // Multiply numbers with different data types
    double multiply(int a, double b) {
        return a * b;
    }
}

public class CalculatorApp {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println("Addition of two integers: " + c.add(10, 20));

        System.out.println("Addition of three integers: " + c.add(10, 20, 30));

        System.out.println("Addition of two doubles: " + c.add(5.5, 4.5));

        System.out.println("Addition of int and double: " + c.add(10, 5.5));

        System.out.println("Multiplication of two integers: " + c.multiply(5, 4));

        System.out.println("Multiplication of three integers: " + c.multiply(2, 3, 4));

        System.out.println("Multiplication of two doubles: " + c.multiply(2.5, 4.0));

        System.out.println("Multiplication of int and double: " + c.multiply(5, 2.5));
    }
}
