package strings;

import java.util.Arrays;

public class Reverse {

    public static void main(String[] args) {

        String str = "my name is khan";
        int number = 12345;
        String input = "Automation";
        System.out.println("Reverse String using StringBuilder & for loop: " + reverseString(str));
        System.out.println("Reverse Word: " + reverseWord(str));
        System.out.println("Reverse Number: " + reverseNumber(number));
        System.out.println("Reverse without inbuilt method: " + Arrays.toString(reverse(input)));
    }

    static String reverseString(String str) {
        StringBuilder result = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--)
            result.append(str.charAt(i));

        return result.toString()
                     .trim();
    }

    static char[] reverse(String str) {
        char[] arr = str.toCharArray();

        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
        return arr;
    }

    static String reverseWord(String str) {
        StringBuilder result = new StringBuilder();
        String[] strArr = str.trim()
                             .split(" ");

        for (int i = strArr.length - 1; i >= 0; i--)
            result.append(strArr[i])
                  .append(" ");

        return result.toString();
    }

    static int reverseNumber(int num) {
        int reversed = 0;
        while (num != 0) {
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        return reversed;
    }

    static String reverseRecursion(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return reverseRecursion(str.substring(1)) + str.charAt(0);
    }
}

/*
 * output:
 * Reverse String using StringBuilder & for loop: nahk si eman ym
 * Reverse Word: khan is name my
 * Reverse Number: 54321
 * Reverse without inbuilt method: [n, o, i, t, a, m, o, t, u, A]
 */