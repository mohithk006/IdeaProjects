package StreamExercises;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Streams {
    //Print squares of first 10 numbers
    public void squaresOfN(int n) {

        IntStream.range(1, n + 1)
                .forEach(element -> System.out.print(element * element + " "));


    }


    public void maxOfNums(List<Integer> ls ) {
        ls.stream().max((a, b) -> Integer.compare(a, b))
                .ifPresent(s -> System.out.println(s));

    }

    // Map the strings to lowercase
    public void toLower(List<String> ls) {
        ls.stream()
                .forEach(element -> System.out.print(element.toLowerCase() + " "));

        // OR

//        ls.stream().map(element -> element.toLowerCase()).forEach(element -> System.out.print(element + " "));
    }

    // print length of each element
    public void len(List<String> ls) {
        ls.stream()
                .map(s -> s.length())
                .forEach(s -> System.out.print(s + " "));
    }

    //Printing initials of people in a list
    public void initial(List<String> ls) {
        ls.stream()
                .map(s -> s.substring(0,1).toUpperCase() + ".")
                .forEach(s -> System.out.print(s + " "));

    }

    // Print squares of first 10 integers and store in a list
    public void squareList() {
        List<Integer> list = IntStream.range(1, 11)
                .map(e -> e * e)
                // convert IntStream to Stream<Integer> type
                .boxed()
                .collect(Collectors.toList());

        System.out.println(list);
    }
}
