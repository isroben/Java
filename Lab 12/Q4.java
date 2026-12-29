
@FunctionalInterface
interface StringProcessor {

    // Abstract method
    String process(String str);
}

public class Q4 {

    public static void main(String[] args) {

        String input = "Hello Java";

        // a) Lambda expression to reverse a string
        StringProcessor reverse = (str) -> {
            return new StringBuilder(str).reverse().toString();
        };

        // b) Lambda expression to convert string to uppercase
        StringProcessor uppercase = (str) -> {
            return str.toUpperCase();
        };

        // Display original string
        System.out.println("Original String: " + input);

        // Test reverse operation
        System.out.println("Reversed String: "
                + reverse.process(input));

        // Test uppercase operation
        System.out.println("Uppercase String: "
                + uppercase.process(input));
    }
}
