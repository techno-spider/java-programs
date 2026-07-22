package strings;

import java.util.HashMap;
import java.util.Map;

public class OccurrenceOfCharacter {
    public static void main(String[] args) {

        String str = "@goog_$   moring$$##";

        countOfCharacter(str);

        //characterCount(str);
    }

    // handle spaces and special characters
    static void countOfCharacter(String str) {
        Map<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }
        System.out.println(map);
    }

    private static void characterCount(String str) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

/*
o/p:
{r=1, g=3, i=1, m=1, n=1, o=3}
*/