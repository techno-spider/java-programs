package stream;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OddEven {
    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Map<Boolean, List<Integer>> even = numbers.stream()
                                                  .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println("Even: " + even.get(true));
        System.out.println("Odd: " + even.get(false));
    }
}

/*
 * Output:
 * Even: [2, 4, 6, 8, 10]
 * Odd: [1, 3, 5, 7, 9]
 * */