package stream;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Reverse {
    public static void main(String[] args) {

        String str = "hello world";
        System.out.println("Original: " + str);

        // Reverse
        String result = IntStream.range(0, str.length())
                                 .mapToObj(i -> str.charAt(str.length() - 1 - i))
                                 .map(String::valueOf)
                                 .collect(Collectors.joining());
        System.out.println("Reversed whole sentence: " + result);

        // Reversed
        String reversed = Arrays.stream(str.split(" "))
                                .map((word) -> new StringBuilder(word).reverse()
                                                                      .toString())
                                .collect(Collectors.joining(" "));
        System.out.println("Reversed: " + reversed);

        // Reversed Word(rearranged word)
        String reversedWord = Arrays.stream(str.split(" "))
                                    .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                                        Collections.reverse(list);
                                        return list.stream();
                                    }))
                                    .collect(Collectors.joining(" "));
        System.out.println("Reversed Word: " + reversedWord);
    }
}

/*
 * output:
 * hello java world
 * [olleh, avaj, dlrow]
 * */