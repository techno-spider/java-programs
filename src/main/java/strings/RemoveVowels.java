package strings;

public class RemoveVowels {
    public static void main(String[] args) {

        String str = "java language";
        String vowels = "aeiouAEIOU";
        StringBuilder output = new StringBuilder();

        for (char c : str.toCharArray()) {
            if (vowels.indexOf(c) == -1) // If character not present in the vowels
                output.append(c);
        }

        System.out.println(output);
    }
}
