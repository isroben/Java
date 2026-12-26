
import java.util.*;

public class Q2 {
    public static void main(String[] args) {

        // 1. ArrayList
        ArrayList<Integer> al = new ArrayList<>();

        al.add(30);
        al.add(10);
        al.add(40);
        al.add(20);

        System.out.println("ArrayList: " + al);

        al.remove(Integer.valueOf(10));
        System.out.println("After removing 10: " + al);

        System.out.println("Search 20: " + al.contains(20));

        Collections.sort(al);
        System.out.println("Sorted ArrayList: " + al);


        // 2. LinkedList
        LinkedList<Integer> ll = new LinkedList<>();

        ll.add(50);
        ll.add(20);
        ll.add(40);
        ll.add(10);

        System.out.println("\nLinkedList: " + ll);

        ll.remove(Integer.valueOf(20));
        System.out.println("After removing 20: " + ll);

        System.out.println("Search 40: " + ll.contains(40));

        Collections.sort(ll);
        System.out.println("Sorted LinkedList: " + ll);


        // 3. HashSet
        HashSet<Integer> hs = new HashSet<>();

        hs.add(30);
        hs.add(10);
        hs.add(40);
        hs.add(20);

        System.out.println("\nHashSet: " + hs);

        hs.remove(10);
        System.out.println("After removing 10: " + hs);

        System.out.println("Search 20: " + hs.contains(20));

        System.out.println("Display HashSet:");
        for (Integer n : hs) {
            System.out.println(n);
        }


        // 4. HashMap
        HashMap<Integer, Integer> hm = new HashMap<>();

        hm.put(1, 100);
        hm.put(2, 200);
        hm.put(3, 300);
        hm.put(4, 400);

        System.out.println("\nHashMap: " + hm);

        hm.remove(2);
        System.out.println("After removing key 2: " + hm);

        System.out.println("Search key 3: " + hm.containsKey(3));

        System.out.println("Display HashMap:");
        for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
