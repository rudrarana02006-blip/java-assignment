/**
 * Task 4: Functional Interface and Lambda Expressions.
 *
 * Defines a functional interface Calculator with a single abstract method compute().
 * Provides lambda implementations for addition, subtraction, and multiplication.
 */
public class Task4_CalculatorLambda {

    // Functional Interface
    @FunctionalInterface
    interface Calculator {
        int compute(int a, int b);
    }

    public static void main(String[] args) {
        System.out.println("=== Task 4: Functional Interface & Lambda Expressions ===\n");

        int x = 20, y = 5;

        // Lambda for Addition
        Calculator addition = (a, b) -> a + b;

        // Lambda for Subtraction
        Calculator subtraction = (a, b) -> a - b;

        // Lambda for Multiplication
        Calculator multiplication = (a, b) -> a * b;

        System.out.println("x = " + x + ", y = " + y);
        System.out.println("Addition       : " + addition.compute(x, y));
        System.out.println("Subtraction    : " + subtraction.compute(x, y));
        System.out.println("Multiplication : " + multiplication.compute(x, y));
    }
}
