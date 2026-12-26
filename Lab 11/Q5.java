
import java.util.ArrayList;
import java.util.Comparator;

class Student {
    int rollNo;
    String name;
    double marks;

    // Constructor
    Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    // Display student details
    public String toString() {
        return rollNo + " " + name + " " + marks;
    }
}

public class Q5 {
    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<Student> students = new ArrayList<>();

        // Add student objects
        students.add(new Student(3, "Rahul", 85));
        students.add(new Student(1, "Amit", 90));
        students.add(new Student(4, "Sita", 75));
        students.add(new Student(2, "Anita", 90));

        // Sort by Marks (Ascending)
        students.sort(Comparator.comparingDouble(s -> s.marks));

        System.out.println("Sorting by Marks:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by Name (Alphabetical)
        students.sort(Comparator.comparing(s -> s.name));

        System.out.println("\nSorting by Name:");
        for (Student s : students) {
            System.out.println(s);
        }

        // Sort by Roll Number (Ascending)
        students.sort(Comparator.comparingInt(s -> s.rollNo));

        System.out.println("\nSorting by Roll Number:");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
