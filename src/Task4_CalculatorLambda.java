public class Task4_CalculatorLambda {

    @FunctionalInterface
    interface Calculator {
        int compute(int a, int b);
    }

    public static void main(String[] args) {
        System.out.println("=== Task 4: Functional Interface & Lambda Expressions ===\n");

        int x = 20, y = 5;

        Calculator addition = (a, b) -> a + b;
        Calculator subtraction = (a, b) -> a - b;
        Calculator multiplication = (a, b) -> a * b;

        System.out.println("x = " + x + ", y = " + y);
        System.out.println("Addition       : " + addition.compute(x, y));
        System.out.println("Subtraction    : " + subtraction.compute(x, y));
        System.out.println("Multiplication : " + multiplication.compute(x, y));
    }
}
