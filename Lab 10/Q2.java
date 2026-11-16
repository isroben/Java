import java.io.*;

public class Q2{
    public static void main(String[] args){
    try{
        FileWriter fw = new FileWriter("person.txt");

        fw.write("Name: Roben\n");
        fw.write("Age: 20\n");
        fw.write("Address: Kathmandu, Nepal\n");
        fw.write("Course: BCA\n");

        fw.close();

        System.out.println("Information written successfully.");

        FileReader fr = new FileReader("person.txt");

        int i;
        System.out.println("\nPersonal Information: ");

        while((i = fr.read()) != -1) { 
            System.out.print((char)i);
        }

        fr.close();
    } catch (IOException e) { 
        System.out.println("Error: " + e);
    }
    }
}




