public class VarargsSum {

    static int sum(int... numbers) {
        int total = 0;

        for (int n : numbers) {
            total = total + n;
        }

        return total;
    }

    public static void main(String[] args) {

        System.out.println("Sum = " + sum(10, 20));
        System.out.println("Sum = " + sum(10, 20, 30));
        System.out.println("Sum = " + sum(1, 2, 3, 4, 5));
    }
}
