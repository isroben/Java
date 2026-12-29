
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Q5 {

    public static void main(String[] args) {

        // Create a list containing positive,
        // negative and duplicate values
        List<Integer> numbers = Arrays.asList(
                2, -3, 4, 2, -3, 5, -1, 4
        );

        // Display original list
        System.out.println("Original List: " + numbers);

        // Remove duplicates and square each number
        List<Integer> result = numbers.stream()
                .distinct()
                .map(n -> n * n)
                .collect(Collectors.toList());

        // Display result
        System.out.println("After Removing Duplicates and Squaring: "
                + result);
    }
}
