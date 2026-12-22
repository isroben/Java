import java.io.*;
import java.util.Scanner;

public class Q4{
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter the word to search: ");
            String word = sc.nextLine();

            FileReader fr = new FileReader("person.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;
            boolean found = false;

            while((line = br.readLine()) != null){
                String[] words = line.split("\\s+");

                for(String w: words){
                    if(w.equalsIgnoreCase(word)){
                        found = true;
                        break;
                    }
                }
                if(found) break;
            }

            if(found) { 
                System.out.println("Word found in the file.");
            }
            else {
                System.out.println("Word not found in the file.");
            }
            
            fr.close();
            br.close();
            sc.close();
        } catch (IOException e) {
            System.out.println("Error Occured: " + e);
        }
    }
}