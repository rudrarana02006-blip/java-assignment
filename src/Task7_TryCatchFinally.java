public class Task7_TryCatchFinally {

    public static void main(String[] args) {
        System.out.println("=== Task 7: try-catch vs try-catch-finally ===\n");

        System.out.println("-- Demo 1: try-catch (dividing 10 / 2) --");
        try {
            int result = 10 / 2;
            System.out.println("Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }

        System.out.println();

        System.out.println("-- Demo 2: try-catch (dividing 10 / 0) --");
        try {
            int result = 10 / 0;
            System.out.println("Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }

        System.out.println();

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

        System.out.println("-- Demo 4: try-catch-finally (dividing 20 / 0, exception thrown) --");
        try {
            int result = 20 / 0;
            System.out.println("Result = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("finally block executed (always runs, even after exception).");
        }
    }
}
