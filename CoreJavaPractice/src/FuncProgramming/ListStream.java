package FuncProgramming;

import java.util.List;

public class ListStream {
    public static void main(String[] args) {
        List<Integer> ls = List.of(1,2,3,34,3,53,4,45);


//        ls.forEach(element -> System.out.print(element + " "));
//        System.out.println();

        List<Integer> list = List.of(1,23,1,4,6,8,53,4);
        list.forEach(element -> System.out.print(element + " "));
        System.out.println();

//        filteringEven(list);
//        sumOfNums(list);

//        sumOfOdds(list);

        map(list);
    }



    // Stream exercise for filtering
    private static void filtering(List<String> ls) {
        ls.stream().filter(element -> element.endsWith("th"))
                .forEach(element -> System.out.println(element + " "));

    }

    // Stream exercise for filtering even numbers
    private static void filteringEven(List<Integer> ls) {
        ls.stream().filter(element -> element % 2 == 0)
                .forEach(element -> System.out.println(element + " "));
    }

    // Stream for printing sum of numbers in a list;
    private static void sumOfNums(List<Integer> ls) {
        int sum = ls.stream().reduce(0, (a, b) -> a + b);

        System.out.println(sum);
    }

    // Stream for sum of odd numbers
    private static void sumOfOdds(List<Integer> ls) {
        int sum = ls.stream().filter(element -> element % 2 == 1).reduce(0, (a, b) -> a + b);

        System.out.println(sum);
    }

    // Stream exercise using map()
    private static void map(List<Integer> ls) {
        // using map() to make the square of numbers
        ls.stream().map(element -> element * element).forEach(element -> System.out.print(element + " "));
    }


}
