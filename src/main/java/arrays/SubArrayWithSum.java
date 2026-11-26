package arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SubArrayWithSum {
    public static void main(String[] args) {
        int[] arr = {1, 4, 20, 3, 10, 5};
        int target = 33;
        System.out.println(Arrays.toString(findSubArray(arr, target)));
    }

    private static int[] findSubArray(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            int complement = sum - target;
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement) + 1, i};
            }
            map.putIfAbsent(sum, i);
        }
        return new int[]{-1, -1};
    }
}

// Input: arr[] = {1, 4, 20, 3, 10, 5}, target = 33
// Output: 2 to 4 (index), -1 for no such array