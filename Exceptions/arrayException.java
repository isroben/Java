public class arrayException{
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5, 6};

        try{
            int sum = 0;
            for(int i=0; i<10; i++){
                sum += arr[i];
            }
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid Index is accessed!");
        }
        finally{
            System.out.println("Program completed.");
        }
    }
}