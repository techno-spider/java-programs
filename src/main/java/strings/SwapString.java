package strings;

/*
 * Swap first and last character
 * */
public class SwapString {
    public static void main(String[] args) {

        String str = "Automation";
        char[] arr = str.toCharArray();

        char temp = arr[0];
        arr[0] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;

        System.out.println(arr);
    }
}

/*
 * output:
 * nutomatioA
 * */