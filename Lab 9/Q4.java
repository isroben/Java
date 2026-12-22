class EvenNumber implements Runnable{
    public void run(){
        System.out.println("Even Numbers.");

        for(int i=100; i<=200; i+=2){
            System.out.println(i + " ");
        }
        System.out.println();
    }
}

class OddNumber extends Thread{
    public void run(){
        System.out.println("Odd Numbers: ");

        for(int i=100+1; i<=200; i+=2){
            System.out.print(i + " ");
        }
        System.out.println();
    }
}

public class Q4{
    public static void main(String[] args){
        
        EvenNumber even = new EvenNumber();
        Thread t1 = new Thread(even);

        OddNumber t2 = new OddNumber();

        t1.start();
        t2.start();
    }
}