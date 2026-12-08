class Student{
    int roll;
    String name;

    Student(int roll, String name){
        this.roll = roll;
        this.name = name;
    }

    Student(Student s){ // copy constructor
        roll = s.roll;
        name = s.name;
    }

    void display(){
        return;
    }
}

public class copyConstructor{
    public static void main(String[] args){
        Student s1 = new Student(2, "Ramesh");

        Student s2 = new Student(s1); // calling copy constructor
    }
}

// doesn't support c++ like copy constructor