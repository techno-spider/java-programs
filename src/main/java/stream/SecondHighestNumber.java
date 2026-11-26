package stream;

import java.util.Arrays;
import java.util.Comparator;

public class SecondHighestNumber {
    public static void main(String[] args) {
        Integer[] numbers = {2, 4, 7, 2, 8, 4, 9, 7};

        Integer secondHighest = Arrays.stream(numbers)
                                      .distinct()
                                      .sorted(Comparator.reverseOrder())
                                      .skip(1)
                                      .findFirst()
                                      .orElseThrow(() -> new IllegalArgumentException("Array too small"));

        System.out.println(secondHighest);
    }
}
