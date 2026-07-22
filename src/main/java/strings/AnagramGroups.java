package strings;

import java.util.*;

public class AnagramGroups {
    public static void main(String[] args) {

        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};

        System.out.println(groupAnagram(words));
    }

    private static List<List<String>> groupAnagram(String[] words) {

        Map<String, List<String>> map = new HashMap<>();


        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = String.valueOf(chars);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key)
               .add(word);
        }
        return new ArrayList<>(map.values());
    }
}

/*
 * [[eat, tea, ate], [bat], [tan, nat]]
 * */