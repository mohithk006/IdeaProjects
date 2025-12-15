package Reflection;

import java.util.ArrayList;
import java.util.List;

public class ReflectionDemo {

    public static void main(String[] args) {
    MyArrayList<Integer> abc = new MyArrayList<>();
    abc.add(113);
    abc.add(115);

    }

}

class MyArrayList<ABCD> {
    ArrayList<ABCD> arr = new ArrayList<>();
    public void add(ABCD e) {
        arr.add(e);
    }
}
