import java.util.Scanner;

class InvalidPhoneException extends Exception{
    InvalidPhoneException(String message){
        super(message);
    }
}

public class Q3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter your Phone Number: ");
            String phNo = sc.nextLine();

            if(phNo.length() != 10 || !phNo.matches("[0-9]+")){
                throw new InvalidPhoneException("Invalid Phone Number.");
            }

            System.out.println("Valid Phone Number: "+ phNo);
        }
        catch (InvalidPhoneException e){
            System.out.println("Exception: " + e);
        }
    }
}