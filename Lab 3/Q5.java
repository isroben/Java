import java.util.Scanner;

public class Q5{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two Operand and a Operator(Sign): ");
        

        int a = sc.nextInt();
        int b = sc.nextInt();

        char c = sc.next().charAt(0);

        switch(c){
            case '+':
            System.out.println("Addition b/w a and b: "+ (a + b));
            break;

            case '-':
            System.out.println("Difference b/w a and b: "+ (a - b));

            case '*':
            System.out.println("Product of a and b: "+ (a * b));

            case '/':
            System.out.println("Ratio of a and b: "+ (a / b));

            case '%':
            System.out.println("Modulo of a and b: "+ (a % b));

            detault:
            System.out.println("Invalid Operator!");
        }
    }
}