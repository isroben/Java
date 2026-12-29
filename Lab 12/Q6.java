
import java.util.Optional;
import java.util.Arrays;
import java.util.List;

public class Q6 {

    public static void main(String[] args) {

        // 1. Demonstrating Optional Class

        String name = "Java Programming";

        // Creating an Optional object
        Optional<String> optionalName = Optional.ofNullable(name);

        // Checking whether a value is present
        if (optionalName.isPresent()) {
            System.out.println("Name: " + optionalName.get());
        }

        // Using orElse() method
        String result = optionalName.orElse("Default Name");
        System.out.println("Result: " + result);

        // Handling an empty Optional
        Optional<String> emptyName = Optional.empty();

        System.out.println("Empty Optional: "
                + emptyName.orElse("No Name Found"));


        // 2. Demonstrating Method References

        List<String> languages = Arrays.asList(
                "Java", "Python", "C++", "JavaScript"
        );

        System.out.println("\nProgramming Languages:");

        // Using method reference
        languages.forEach(System.out::println);
    }
}
