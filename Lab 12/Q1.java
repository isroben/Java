
class Singleton {

    // Static instance of Singleton class
    private static Singleton instance;

    // Private constructor prevents object creation
    // from outside the class
    private Singleton() {
        System.out.println("Singleton object created.");
    }

    // Synchronized method to ensure thread safety
    public static synchronized Singleton getInstance() {

        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }

    // Method to display a message
    public void display() {
        System.out.println("Hello! I am a Singleton object.");
    }
}

public class Q1 {
    public static void main(String[] args) {

        // Creating multiple threads
        Thread t1 = new Thread(() -> {
            Singleton obj1 = Singleton.getInstance();
            obj1.display();
            System.out.println("Thread 1: " + obj1);
        });

        Thread t2 = new Thread(() -> {
            Singleton obj2 = Singleton.getInstance();
            obj2.display();
            System.out.println("Thread 2: " + obj2);
        });

        Thread t3 = new Thread(() -> {
            Singleton obj3 = Singleton.getInstance();
            obj3.display();
            System.out.println("Thread 3: " + obj3);
        });

        // Starting all threads
        t1.start();
        t2.start();
        t3.start();
    }
}
