import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Task 9: Custom InvalidAgeException with java.util.logging.
 *
 * Handles the exception and logs the error to a file (age_errors.log)
 * using java.util.logging.
 */

// ── Custom Exception Class ────────────────────────────────────────────────────
class InvalidAgeExceptionLogged extends Exception {
    public InvalidAgeExceptionLogged(String message) {
        super(message);
    }
}

// ── Main Demo Class ───────────────────────────────────────────────────────────
public class Task9_LoggingException {

    // Logger instance for this class
    private static final Logger logger = Logger.getLogger(Task9_LoggingException.class.getName());

    /**
     * Sets up a FileHandler so log messages are written to 'age_errors.log'.
     */
    static void setupLogger() throws IOException {
        // Remove default console handler for cleaner output
        logger.setUseParentHandlers(false);

        FileHandler fileHandler = new FileHandler("age_errors.log", true);
        fileHandler.setFormatter(new SimpleFormatter());
        logger.addHandler(fileHandler);
        logger.setLevel(Level.ALL);
    }

    /**
     * Validates the age; throws InvalidAgeExceptionLogged if age < 18.
     */
    static void validateAge(int age) throws InvalidAgeExceptionLogged {
        if (age < 18) {
            throw new InvalidAgeExceptionLogged("Invalid age: " + age + " (must be >= 18)");
        }
        System.out.println("Age " + age + " is valid.");
        logger.info("Age validation passed for age: " + age);
    }

    public static void main(String[] args) {
        System.out.println("=== Task 9: InvalidAgeException with java.util.logging ===\n");

        try {
            setupLogger();
        } catch (IOException e) {
            System.err.println("Could not set up file logger: " + e.getMessage());
            return;
        }

        int[] testAges = {20, 14, 18, 10};

        for (int age : testAges) {
            try {
                System.out.print("Validating age " + age + " -> ");
                validateAge(age);
            } catch (InvalidAgeExceptionLogged e) {
                System.out.println("Exception: " + e.getMessage());
                // Log the error to the file
                logger.log(Level.SEVERE, "InvalidAgeException caught: " + e.getMessage(), e);
            }
        }

        System.out.println("\nCheck 'age_errors.log' for logged error details.");
    }
}
