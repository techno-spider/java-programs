package practice;

import java.util.Arrays;


public class Gogo {


    public static void main(String[] args) {

        int[] arr = {1, 1, 0, 1, 1, 0, 0, 1, 0, 1, 0};
        System.out.println("Before segregation: " + Arrays.toString(arr));
        segregateArray(arr);
        System.out.println("After segregation: " + Arrays.toString(arr));
    }

    private static void segregateArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            while (arr[left] == 0 && left < right)
                left++;
            while (arr[right] == 1 && left < right)
                right--;
            if (left < right) {
                arr[left] = 0;
                arr[right] = 1;
                left++;
                right--;
            }
        }
    }
}
