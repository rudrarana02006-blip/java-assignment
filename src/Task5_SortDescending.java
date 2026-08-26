import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Task 5: Sort a list of strings in descending order using a lambda expression.
 */
public class Task5_SortDescending {
    public static void main(String[] args) {
        System.out.println("=== Task 5: Sort Strings in Descending Order (Lambda) ===\n");

        List<String> names = new ArrayList<>(Arrays.asList(
                "Banana", "Apple", "Mango", "Cherry", "Grapes", "Date"
        ));

        System.out.println("Original list : " + names);

        // Sort in descending order using a lambda expression
        names.sort((s1, s2) -> s2.compareTo(s1));

        System.out.println("Sorted (desc) : " + names);
    }
}
