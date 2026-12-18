public class Q1{
    public static void main(String[] args){
        // Arithmetic Exception
        try{
            int a = 10, b = 0;
            int result = a/b;
            System.out.println("Result+ "+ result);
        }
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException: "+ e);
        }
        
        // ArrayIndexOutOfBoundsException
        try{
            int arr[] = {10, 20, 30};
            System.out.println(arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundsException: " + e);
        }

        // Null Pointer Exception
        try{
            String str = null;
            System.out.println(str.length());
        }
        catch (NullPointerException e){
            System.out.println("NullPointerException: "+ e);
        }

        // NumberFormatException
        try{
            String s = "ABC";
            int num = Integer.parseInt(s);
            System.out.println("Number: " + num);
        }
        catch (NumberFormatException e){
            System.out.println("NumberFormatException: " + e);
        }
    }
}