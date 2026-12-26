
// Generic Superclass
class Parent<T> {
    T value;

    Parent(T value) {
        this.value = value;
    }

    void display() {
        System.out.println("Value from Parent class: " + value);
    }
}

// Generic Subclass
class Child<T> extends Parent<T> {

    T data;

    Child(T value, T data) {
        super(value);
        this.data = data;
    }

    void show() {
        System.out.println("Value from Child class: " + data);
    }
}

// Main Class
public class Q7 {
    public static void main(String[] args) {

        // Create object of generic subclass
        Child<Integer> obj1 = new Child<>(100, 200);

        obj1.display();
        obj1.show();

        // Create another object using String type
        Child<String> obj2 = new Child<>("Hello", "Java");

        obj2.display();
        obj2.show();
    }
}
