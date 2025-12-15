package ComparatorComparble;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Cricketer {
    int runs;
    String name;

    public Cricketer(String name, int runs) {
        this.name = name;
        this.runs = runs;
    }

    @Override
    public String toString() {
        return name + " " + runs;
    }
}

public class ComparatorDemo {
    public static void main(String[] args) {
        List<Cricketer> players = Arrays.asList(
                new Cricketer("Virat", 12200),
                new Cricketer("Rohit", 11600),
                new Cricketer("Gill", 2400),
                new Cricketer("Dhoni", 10700)
        );

//        Collections.sort(players, new Comparator<Cricketer>() {
//            @Override
//            public int compare(Cricketer o1, Cricketer o2) {
//                return Integer.compare(o2.runs, o1.runs);
//            }
//        });

        //or

        Collections.sort(players, Comparator.comparing(a -> a.runs));


        // or

        Collections.sort(players, (a, b) -> a.name.compareTo(b.name));

        System.out.println(players);

    }
}
