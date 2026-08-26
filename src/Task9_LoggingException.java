import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

class InvalidAgeExceptionLogged extends Exception {
    public InvalidAgeExceptionLogged(String message) {
        super(message);
    }
}

public class Task9_LoggingException {

    private static final Logger logger = Logger.getLogger(Task9_LoggingException.class.getName());

    static void setupLogger() throws IOException {
        logger.setUseParentHandlers(false);
        FileHandler fileHandler = new FileHandler("age_errors.log", true);
        fileHandler.setFormatter(new SimpleFormatter());
        logger.addHandler(fileHandler);
        logger.setLevel(Level.ALL);
    }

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
                logger.log(Level.SEVERE, "InvalidAgeException caught: " + e.getMessage(), e);
            }
        }

        System.out.println("\nCheck 'age_errors.log' for logged error details.");
    }
}
