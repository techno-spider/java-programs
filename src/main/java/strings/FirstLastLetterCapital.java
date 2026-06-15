package strings;

import java.util.Arrays;
import java.util.stream.Collectors;

public class FirstLastLetterCapital {
    public static void main(String[] args) {

        String input = "java selenium automation";

        System.out.println("First letter Capital: " + firstLetterCapital(input));
        System.out.println("Last Letter Capital: " + lastLetterCapital(input));
        System.out.println("First Letter Capital Using Stream: " + firstLetterCapUsingStream(input));
        System.out.println("Last Letter Capital Using Stream: " + lastLetterCapUsingStream(input));
    }

    // first letter capital
    public static String firstLetterCapital(String str) {
        char[] chars = str.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != ' ' && (i == 0 || chars[i - 1] == ' ')) {
                chars[i] = Character.toUpperCase(chars[i]);
            }
        }
        return new String(chars);
    }

    // last letter capital
    public static String lastLetterCapital(String str) {
        char[] chars = str.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != ' ' && (i == chars.length - 1 || chars[i + 1] == ' ')) {
                chars[i] = Character.toUpperCase(chars[i]);
            }
        }
        return new String(chars);
    }

    // First letter capital using Stream
    public static String firstLetterCapUsingStream(String str) {
        return Arrays.stream(str.trim()
                                .split("\\s+"))
                     .map(word -> word.substring(0, 1)
                                      .toUpperCase() + word.substring(1)
                                                           .toLowerCase())
                     .collect(Collectors.joining(" "));
    }

    // Last letter capital using Stream
    public static String lastLetterCapUsingStream(String str) {
        return Arrays.stream(str.trim()
                                .split(" "))
                     .map(word -> word.substring(0, word.length() - 1) + word.substring(word.length() - 1)
                                                                             .toUpperCase())
                     .collect(Collectors.joining(" "));
    }
}


/*
 * First letter Capital: Java Selenium Automation
 * Last Letter Capital: javA seleniuM automatioN
 * First Letter Capital Using Stream: Java Selenium Automation
 * Last Letter Capital Using Stream: javA seleniuM automatioN
 */