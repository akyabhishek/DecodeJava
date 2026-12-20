package streams;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamMethods {

    static List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 15, 2, 3, 4, 5);

    public static void main(String[] args) {


        System.out.println("Stream methods in Java : Intermediate and Terminal Operations");
        System.out.println("--------------------------------------------------------------");
        list.stream().forEach(num -> System.out.print(num + " "));
        System.out.println(); // Print a newline after all numbers
        System.out.println("--------------------------------------------------------------");
        System.out.println("Intermediate Operations:");
        intermediateOperations();
        System.out.println("--------------------------------------------------------------");
        System.out.println("Terminal Operations:");
        terminalOperations();
        System.out.println("--------------------------------------------------------------");

        //forEach takes a Consumer and returns void
        System.out.println("All numbers:");
        list.stream().forEach(num -> System.out.print(num + " "));
        System.out.println(); // Print a newline after all numbers
    }

    public static void intermediateOperations() {

        //filter takes a Predicate and returns a stream that contains only elements that match the predicate
        System.out.println("Filter even numbers:");
        List<Integer> even = list.stream().filter(num -> num % 2 == 0).collect(Collectors.toList());
        System.out.println(even);

        //map takes a Function and returns a stream of transformed elements
        System.out.println("Squares of numbers:");
        List<Integer> squares = list.stream().map(num -> num * num).collect(Collectors.toList());
        System.out.println(squares);

        //distinct returns a stream of unique elements
        System.out.println("Distinct numbers:");
        List<Integer> distinct = list.stream().distinct().collect(Collectors.toList());
        System.out.println(distinct);


        //sorted takes Comparator and returns stream
        System.out.println("Sorted numbers:");
        List<Integer> sorted = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(sorted);

        //limit takes a long and returns a stream of limited size
        System.out.println("First 5 numbers:");
        List<Integer> limited = list.stream().limit(5).collect(Collectors.toList());
        System.out.println(limited);

        //skip takes a long and returns a stream that skips the first n elements
        System.out.println("Numbers after skipping first 5:");
        List<Integer> skipped = list.stream().skip(5).collect(Collectors.toList());
        System.out.println(skipped);

        //count returns a long that represents the number of elements in the stream
        System.out.println("Total number of elements:");
        long count = list.stream().count();
        System.out.println(count);

    }


    public static void terminalOperations() {
        //reduce takes a BinaryOperator and returns an Optional that contains the result of the reduction
        System.out.println("Sum of numbers:");
        int sum = list.stream().reduce(0, (a, b) -> a + b);
        System.out.println(sum);

        //collect takes a Collector and returns a collection of elements
        System.out.println("Collecting even numbers into a list:");
        List<Integer> evenList = list.stream().filter(num -> num % 2 == 0).collect(Collectors.toList());
        System.out.println(evenList);

        //anyMatch takes a Predicate and returns true if any element matches the predicate
        System.out.println("Any number greater than 10?");
        boolean anyGreaterThan10 = list.stream().anyMatch(num -> num > 10);
        System.out.println(anyGreaterThan10);

        //allMatch takes a Predicate and returns true if all elements match the predicate
        System.out.println("All numbers are positive?");
        boolean allPositive = list.stream().allMatch(num -> num > 0);
        System.out.println(allPositive);

        //noneMatch takes a Predicate and returns true if no elements match the predicate
        System.out.println("No negative numbers?");
        boolean noneNegative = list.stream().noneMatch(num -> num < 0);
        System.out.println(noneNegative);

        //findFirst returns an Optional that contains the first element of the stream
        System.out.println("First number:");
        list.stream().findFirst().ifPresent(System.out::println);

        //findAny returns an Optional that contains any element of the stream
        System.out.println("Any number:");
        list.stream().findAny().ifPresent(System.out::println);

        //findMax returns an Optional that contains the maximum element of the stream
        System.out.println("Maximum number:");
        list.stream().max(Comparator.naturalOrder()).ifPresent(System.out::println);

        //findMin returns an Optional that contains the minimum element of the stream
        System.out.println("Minimum number:");
        list.stream().min(Comparator.naturalOrder()).ifPresent(System.out::println);


    }
}

