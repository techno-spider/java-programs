package strings;

public class StringReverse {
    public static void main(String[] args) {
        String str = "Java Selenium";
        System.out.println(reverseUsingRecursion(str));
        System.out.println(reverseWithoutInBuiltMethod(str));
    }

    public static String reverseUsingRecursion(String str) {
        if (str == null || str.isBlank()) {
            return str;
        } else {
            return reverseUsingRecursion(str.substring(1)) + str.charAt(0);
        }
    }

    public static String reverseWithoutInBuiltMethod(String str) {
        char[] chars = str.toCharArray();

        int start = 0;
        int end = chars.length - 1;

        while (start < end) {
            char temp = chars[start];
            chars[start] = chars[end];
            chars[end] = temp;

            start++;
            end--;
        }
        return new String(chars);
    }
}

/*
 * output:
 * !dlroW ,olleH
 */