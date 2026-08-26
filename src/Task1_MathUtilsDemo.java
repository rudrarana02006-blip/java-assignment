import utilities.MathUtils;

/**
 * Task 1: Demonstrates the use of the 'utilities' package and MathUtils class.
 * Creates an instance of MathUtils and calls the add() method.
 */
public class Task1_MathUtilsDemo {
    public static void main(String[] args) {
        MathUtils math = new MathUtils();

        int a = 15, b = 27;
        int result = math.add(a, b);

        System.out.println("=== Task 1: MathUtils Package Demo ===");
        System.out.println("Number 1 : " + a);
        System.out.println("Number 2 : " + b);
        System.out.println("Sum      : " + result);
    }
}
