import shapes.Circle;
import shapes.Rectangle;
import shapes.Shape;

/**
 * Task 2: Demonstrates the 'shapes' package.
 * Uses the Shape interface with Circle and Rectangle implementations.
 */
public class Task2_ShapesDemo {
    public static void main(String[] args) {
        System.out.println("=== Task 2: Shapes Package Demo ===\n");

        Shape circle = new Circle(7.0);
        System.out.println(circle);
        System.out.printf("  Area      : %.2f%n", circle.area());
        System.out.printf("  Perimeter : %.2f%n", circle.perimeter());

        System.out.println();

        Shape rectangle = new Rectangle(10.0, 4.5);
        System.out.println(rectangle);
        System.out.printf("  Area      : %.2f%n", rectangle.area());
        System.out.printf("  Perimeter : %.2f%n", rectangle.perimeter());
    }
}
