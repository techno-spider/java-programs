package strings;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseSpecificWord {
    public static void main(String[] args) {

        String str = "This is a java coding test. All the best!";

        String[] words = str.trim()
                            .split(" ");
        List<String> targetWords = Arrays.asList("This", "java", "best!");

        String result = Arrays.stream(words)
                              .map(word -> targetWords.contains(word) ?
                                           new StringBuilder(word).reverse()
                                                                  .toString() :
                                           word)
                              .collect(Collectors.joining(" "));

        System.out.println(result);

    }
}

/*
 * output: sihT is a avaj coding test. All the !tseb
 * */