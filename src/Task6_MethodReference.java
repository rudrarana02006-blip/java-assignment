import java.util.Arrays;
import java.util.List;

public class Task6_MethodReference {

    public static int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        System.out.println("=== Task 6: Method Reference Demo ===\n");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("Numbers and their squares:");
        numbers.stream()
               .forEach(n -> System.out.printf("  %2d  ->  %3d%n", n, Task6_MethodReference.square(n)));

        System.out.println("\nUsing Method Reference (Task6_MethodReference::square):");
        numbers.stream()
               .map(Task6_MethodReference::square)
               .forEach(sq -> System.out.print(sq + " "));
        System.out.println();
    }
}
