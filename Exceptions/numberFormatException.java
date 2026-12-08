import java.util.Scanner;

public class numberFormatException{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string: ");
        String str = sc.nextLine();
        Integer num = 0;

        try{
            num = Integer.parseInt(str);
        }
        catch (NumberFormatException e){
            System.out.println("String contains invalid symbols.");
        }
        finally{
            System.out.println("Program completed.");
        }
    }
}