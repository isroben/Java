import java.util.ArrayList;

class MyGeneric <T1, T2>{
    Integer val;
    private T1 t1;
    private T2 t2;

    public MyGeneric(int val, T1 t1, T2 t2){
        this.val = val;
        this.t1 = t1;
        this.t2 = t2;
    }
    T1 getT1(){
        return t1;
    }
}

public class generic{
    public static void main(String[] args) throws Exception{
        ArrayList<Integer> list = new ArrayList();

        list.add(54);
        list.add(82);

        int num = list.get(0);

        MyGeneric<String, String> g1 = new MyGeneric<>(56, "Harry", "Roben");

    }
}