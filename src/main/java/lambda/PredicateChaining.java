package lambda;

import java.util.List;
import java.util.function.Predicate;

public class PredicateChaining {
    public static void main(String[] args) {

        List<Integer> numbers = List.of(4, 8, 11, 12, 15, 18, 20, 25);

        Predicate<Integer> isGreaterThanTen = n -> n > 10;
        Predicate<Integer> isEven = n -> n % 2 == 0;

        List<Integer> result = numbers.stream()
                                      .filter(isGreaterThanTen.and(isEven))
                                      .toList();
        System.out.println(result);
    }
}

/*
 * output: [12, 18, 20]
 * */