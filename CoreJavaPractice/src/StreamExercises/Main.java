package StreamExercises;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Streams stream = new Streams();
        Method[] streamMethods = stream.getClass().getMethods();

        for (Method method : streamMethods) {
            // .isSynthetic() checks if it's a compiler-generated method
            if (!method.isSynthetic()) {
                System.out.println(method.getName());
            }
        }
        stream.squaresOfN(10);
        System.out.println();
        stream.squareList();



        List<Integer> numbers = List.of(3, 8, 12, 5, 7, 3, 8, 15, 2, 10);

        stream.maxOfNums(numbers);
        System.out.println();

        List<String> names = new ArrayList<>(List.of("Alice", "Bob", "CHARLIE", "david", "Eve", "Bob", "aLIce"));

        stream.toLower(names);
        System.out.println();

        stream.len(names);
        List<Double> prices = List.of(12.5, 7.99, 12.5, 19.0, 3.49, 9.99, 7.99);
        List<String> sentences = List.of(
                "Java is fun",
                "Streams are powerful",
                "Practice makes perfect"
        );

        System.out.println(names);

    }
}
