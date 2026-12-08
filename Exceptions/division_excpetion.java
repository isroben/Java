import java.util.Scanner;
public class division_excpetion{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a and b: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        try{
            int result = a / b;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e){
            System.out.println("Error occured: ");
        }
        finally{
            System.out.println("Program completed!");
            sc.close();
        }
    }
}