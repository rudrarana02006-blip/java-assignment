public class Task10_FactorialThrowThrows {

    static long factorial(int n) throws IllegalArgumentException {
        if (n < 0) {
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
