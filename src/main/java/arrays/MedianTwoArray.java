package arrays;

import java.util.Arrays;

public class MedianTwoArray {
    public static void main(String[] args) {

        int[] arr1 = {7, 2};
        int[] arr2 = {3, 6};

        System.out.println(findMedianSortedArray(arr1, arr2));
    }

    public static double findMedianSortedArray(int[] arr1, int[] arr2) {

        int[] mergedArray = new int[arr1.length + arr2.length];

        System.arraycopy(arr1, 0, mergedArray, 0, arr1.length);
        System.arraycopy(arr2, 0, mergedArray, arr1.length, arr2.length);

        Arrays.sort(mergedArray);

        int newLength = mergedArray.length;
        int mid = newLength / 2;
        return newLength % 2 == 0 ? (mergedArray[mid - 1] + mergedArray[mid]) / 2.0 : mergedArray[mid];
    }
}


/*
* output: 4.5
* */