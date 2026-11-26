package lambda;

import java.util.List;
import java.util.function.Predicate;

public class PredicateNegate {
    public static void main(String[] args) {

        List<String> words = List.of("Apple", "Banana", "Avocado", "Cherry", "Almond");

        Predicate<String> startsWithA = word -> word.startsWith("A");

        List<String> result = words.stream()
                                   .filter(startsWithA.negate())
                                   .toList();

        System.out.println(result);
    }
}


/*
 * output: [Banana, Cherry]
 * */