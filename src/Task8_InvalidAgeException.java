/**
 * Task 8: Custom Exception - InvalidAgeException.
 *
 * Defines a custom checked exception that is thrown when a user's age is less than 18.
 * Demonstrates its use in a method that validates age.
 */

// ── Custom Exception Class ────────────────────────────────────────────────────
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

// ── Main Demo Class ───────────────────────────────────────────────────────────
public class Task8_InvalidAgeException {

    /**
     * Validates the age of a user.
     * Throws InvalidAgeException if age < 18.
     */
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Access denied! Age " + age + " is less than 18.");
        }
        System.out.println("Access granted. Age " + age + " is valid.");
    }

    public static void main(String[] args) {
        System.out.println("=== Task 8: Custom InvalidAgeException Demo ===\n");

        int[] testAges = {25, 15, 18, 12, 30};

        for (int age : testAges) {
            try {
                System.out.print("Checking age " + age + " -> ");
                validateAge(age);
            } catch (InvalidAgeException e) {
                System.out.println("InvalidAgeException caught: " + e.getMessage());
            }
        }
    }
}
