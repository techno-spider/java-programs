package strings;

public class RemoveDuplicateCharacter {
    public static void main(String[] args) {
        String str = "programming";
        System.out.println(removeDuplicate(str));
    }

    static String removeDuplicate(String str) {
        StringBuilder output = new StringBuilder();

        for (char c : str.toCharArray()) {
            if (output.indexOf(String.valueOf(c)) == -1)
                output.append(c);
        }
        return output.toString();
    }
}

/*
 * output: progamin
 */
