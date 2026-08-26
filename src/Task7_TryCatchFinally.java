/**
 * Task 7: Demonstrates try-catch vs try-catch-finally blocks.
 *
 * Shows ArithmeticException handling when dividing by zero, and proves
 * that 'finally' always executes regardless of whether an exception occurred.
 */
public class Task7_TryCatchFinally {

    public static void main(String[] args) {
        System.out.println("=== Task 7: try-catch vs try-catch-finally ===\n");

        // --- Demo 1: try-catch (no finally) ---
        System.out.println("-- Demo 1: try-catch (dividing 10 / 2) --");
        try {
            int result = 10 / 2;
            System.out.println("Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }

        System.out.println();

        // --- Demo 2: try-catch where exception IS thrown ---
        System.out.println("-- Demo 2: try-catch (dividing 10 / 0) --");
        try {
            int result = 10 / 0;   // This throws ArithmeticException
            System.out.println("Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }

        System.out.println();

        // --- Demo 3: try-catch-finally (no exception) ---
        System.out.println("-- Demo 3: try-catch-finally (dividing 20 / 4, no exception) --");
        try {
            int result = 20 / 4;
            System.out.println("Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("finally block executed (always runs).");
        }

        System.out.println();

        // --- Demo 4: try-catch-finally (with exception) ---
        System.out.println("-- Demo 4: try-catch-finally (dividing 20 / 0, exception thrown) --");
        try {
            int result = 20 / 0;   // ArithmeticException
            System.out.println("Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("finally block executed (always runs, even after exception).");
        }
    }
}
