import java.io.*;

class Employee implements Serializable{ 
    String Eid;
    String name;
    Double salary;
    String Department;

    Employee(String Eid, String name, Double salary, String Dept){
        this.Eid = Eid;
        this.name = name;
        this.salary = salary;
        this.Department = Dept;
    }
    void displayDetails() {
        System.out.println("Employee Id: " + Eid);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + Department);
    }
}

public class Q5 { 
    public static void main(String[] args) {
        try{
            Employee e1 = new Employee("13A", "Harsh", 10000.0, "IT");
            Employee e2 = new Employee("19C", "Roben", 13000.0, "IT");
            Employee e3 = new Employee("11A", "Krish", 9000.0, "HR");
            Employee e4 = new Employee("03C", "Kritika", 9500.0, "Marketing");

            FileOutputStream fop = new FileOutputStream("persons.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fop);

            oos.writeObject(e1);
            oos.writeObject(e2);
            oos.writeObject(e3);
            oos.writeObject(e4);

            oos.close();
            fop.close();

            System.out.println("Object written successfully in File.");

            FileInputStream fip = new FileInputStream("persons.txt");
            ObjectInputStream ois = new ObjectInputStream(fip);

            while(true){
                Employee s = (Employee) ois.readObject();
                s.displayDetails();
            }
        }
        catch (IOException | ClassNotFoundException e) {
            System.out.println("Error Occured: " + e);
        }
    }
}