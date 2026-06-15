package strings;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class HighestOccurringCharacter {

    public static void main(String[] args) {

        String str = "Programmingggg";

        getHighestOccurringCharacter(str);
    }

    public static void getHighestOccurringCharacter(String str) {
        str.chars()
           .mapToObj(c -> (char) c)
           .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
           .entrySet()
           .stream()
           .max(Map.Entry.comparingByValue())
           .ifPresent(maxEntry -> System.out.println("Highest occurring character: '"
                                                     + maxEntry.getKey()
                                                     + "' appears "
                                                     + maxEntry.getValue()
                                                     + " times"));
    }
}

/*
 * output:
 * Highest occurring character: 'g' appears 5 times
 * */