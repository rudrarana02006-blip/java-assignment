import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task5_SortDescending {
    public static void main(String[] args) {
        System.out.println("=== Task 5: Sort Strings in Descending Order (Lambda) ===\n");

        List<String> names = new ArrayList<>(Arrays.asList(
                "Banana", "Apple", "Mango", "Cherry", "Grapes", "Date"
        ));

        System.out.println("Original list : " + names);

        names.sort((s1, s2) -> s2.compareTo(s1));

        System.out.println("Sorted (desc) : " + names);
    }
}
