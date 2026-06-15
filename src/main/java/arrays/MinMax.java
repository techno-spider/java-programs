package arrays;

public class MinMax {
    public static void main(String[] args) {

        int[] arr = {31, 15, 17, 75, 7, 10, 46};
        int min = arr[0], max = arr[0];


        for (int num : arr) {
            if (num > max) {
                max = num;
            } else if (num < min) {
                min = num;
            }
        }

        System.out.println("Min: " + min + " and Max: " + max);
    }
}
