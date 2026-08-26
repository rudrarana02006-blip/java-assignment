import java.util.ArrayList;
import java.util.List;

/**
 * Task 3: Demonstrates importing from java.util.
 * Uses ArrayList to store and display a list of integers.
 */
public class Task3_ArrayListDemo {
    public static void main(String[] args) {
        System.out.println("=== Task 3: java.util.ArrayList Demo ===\n");

        // Create and populate an ArrayList of integers
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(45);
        numbers.add(3);
        numbers.add(78);
        numbers.add(22);
        numbers.add(56);

        System.out.println("Elements in the ArrayList:");
        for (int num : numbers) {
            System.out.println("  " + num);
        }

        System.out.println("\nSize of list : " + numbers.size());
        System.out.println("Element at index 2 : " + numbers.get(2));

        numbers.remove(Integer.valueOf(3));
        System.out.println("\nAfter removing '3': " + numbers);
    }
}
