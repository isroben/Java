import java.util.Scanner;

public class Q2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter your account balance: ");
            double balance = sc.nextDouble();

            System.out.println("Enter the amount you want to withdraw: ");
            double withdraw = sc.nextDouble();

            if(withdraw < balance){
                double remainingBlnc = balance - withdraw;
                System.out.println("Remaining Balance: " + remainingBlnc);
            }
            else{
                throw new Exception("Insufficient balance! Withdrawal cannot be completed.");
            }
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}