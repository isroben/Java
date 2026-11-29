public class Q1{
    public static void main(String[] args) {
        // Wrapper class
        Integer num = 100;
        Double radius = 10.3;
        Character ch = 'A';
        Boolean status = false;

        System.out.println("Printing Wrappe class value: ");
        System.out.println("Ingeger: " + num);
        System.out.println("Double: " + radius);
        System.out.println("Character: " + ch);
        System.out.println("Boolean: " + status);

        // Auto boxing
        int a = 5;
        double b = 7.9;
        char c = 'C';
        boolean d = false;

        Integer obj1 = a;
        Double obj2 = b;
        Character obj3 = c;
        Boolean obj4 = d;

        System.out.println("Auto-Boxed Values: ");
        System.out.println("Integer Object: " + obj1);
        System.out.println("Double Object: " + obj2);
        System.out.println("Character Object: " + obj3);
        System.out.println("Boolean Object: " + obj4);


        // Auto-Unboxing
        int x = obj1;
        double y = obj2;
        char z = obj3;
        boolean w = obj4;

        System.out.println("Unboxed Values: ");
        System.out.println("Premitive int: " + x);
        System.out.println("Premitive double: " + y);
        System.out.println("Premitive char: " + z);
        System.out.println("Premitive boolean: " + w);
    }
}