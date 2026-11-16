import java.io.*;

class Student implements Serializable {
    int roll;
    String name;
    String address;
    String phone;

    Student(int roll, String name, String address, String phone){
        this.roll = roll;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }
}

public class Q6 {
    public static void main(String[] args){
        try{
            Student s1 = new Student(1, "Roben", "Dhading", "9812345678");
            Student s2 = new Student(1, "Sagar", "Lalitpur", "9887654321");
            Student s3 = new Student(1, "Krish", "Kathmandu", "9845678123");

            FileOutputStream fop = new FileOutputStream("students.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fop);

            oos.writeObject(s1);
            oos.writeObject(s2);
            oos.writeObject(s3);

            oos.close();
            fop.close();

            // Reading Objects
            FileInputStream fip = new FileInputStream("students.txt");
            ObjectInputStream oip = new ObjectInputStream(fip);

            System.out.println("Displaying details: ");
            for(int i=0; i<3; i++){
                Student s = (Student) oip.readObject();

                if((s.address).equalsIgnoreCase("lalitpur")) {
                    System.out.println("Roll: " + s.roll);
                    System.out.println("Name: " + s.name);
                    System.out.println("Address: " + s.address);
                    System.out.println("Phone No: " + s.phone);
                }
            }

            oip.close();
            fip.close();
        }
        catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e);
        }
    }
}

