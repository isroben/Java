
import java.util.ArrayList;
import java.util.Iterator;

public class Q4 {
    public static void main(String[] args) {

        // Create an ArrayList
        ArrayList<Integer> numbers = new ArrayList<>();

        // Add elements to the ArrayList
        numbers.add(10);
        numbers.add(15);
        numbers.add(20);
        numbers.add(25);
        numbers.add(30);
        numbers.add(35);

        // Display original ArrayList
        System.out.println("Original ArrayList: " + numbers);

        // Create an Iterator
        Iterator<Integer> itr = numbers.iterator();

        // Remove even numbers
        while (itr.hasNext()) {
            int num = itr.next();

            if (num % 2 == 0) {
                itr.remove();
            }
        }

        // Display updated ArrayList
        System.out.println("ArrayList after removing even numbers: " + numbers);
    }
}
