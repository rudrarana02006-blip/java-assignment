/**
 * Task 10: Demonstrates 'throw' and 'throws' keywords.
 *
 * Calculates the factorial of a number.
 * Throws an IllegalArgumentException (using 'throw') if the input is negative.
 * The method declares the exception using 'throws'.
 *
 * Key Concepts:
 *   throw  - used inside a method body to actually throw an exception
 *   throws - used in a method signature to declare which exceptions it may throw
 */
public class Task10_FactorialThrowThrows {

    /**
     * Computes the factorial of n.
     * Uses 'throws' in the signature and 'throw' in the body.
     *
     * @param n input number (must be >= 0)
     * @return factorial of n
     * @throws IllegalArgumentException if n is negative
     */
    static long factorial(int n) throws IllegalArgumentException {
        if (n < 0) {
            // 'throw' raises the exception immediately
            throw new IllegalArgumentException(
                    "Factorial is not defined for negative numbers. Received: " + n);
        }
        if (n == 0 || n == 1) return 1;

        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("=== Task 10: throw & throws – Factorial Demo ===\n");

        int[] inputs = {0, 1, 5, 10, -3, -1, 7};

        for (int num : inputs) {
            try {
                System.out.printf("factorial(%3d) = %d%n", num, factorial(num));
            } catch (IllegalArgumentException e) {
                System.out.println("IllegalArgumentException: " + e.getMessage());
            }
        }
    }
}
