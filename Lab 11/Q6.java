
import java.util.*;

public class Q6 {

    // Unbounded wildcard (<?>)
    static void display(List<?> list) {
        System.out.println("Unbounded Wildcard:");
        for (Object obj : list) {
            System.out.println(obj);
        }
    }

    // Upper bounded wildcard (<? extends Number>)
    static double sum(List<? extends Number> list) {
        double total = 0;
        for (Number n : list) {
            total += n.doubleValue();
        }
        return total;
    }

    // Lower bounded wildcard (<? super Integer>)
    static void addNumbers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("Lower Bounded Wildcard:");
        System.out.println(list);
    }

    public static void main(String[] args) {

        // Unbounded wildcard
        List<String> names = Arrays.asList("Ram", "Sita", "Hari");
        display(names);

        // Upper bounded wildcard
        List<Integer> numbers = Arrays.asList(10, 20, 30);
        System.out.println("Sum = " + sum(numbers));

        // Lower bounded wildcard
        List<Number> values = new ArrayList<>();
        addNumbers(values);
    }
}
