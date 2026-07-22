package arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumArray {
    public static void main(String[] args) {

        int[] nums = {2, 8, 10, 4, 7, 12};
        int target = 15;

        System.out.println("Using HashMap(Indexes): " + Arrays.toString(twoSumMap(nums, target)));
        System.out.println("Using HashMap(Values): " + Arrays.toString(twoSumValues(nums, target)));
        System.out.println("For loop indexes: " + Arrays.toString(twoSumForLoop(nums, target)));
        System.out.println("For loop values: " + Arrays.toString(twoSumForValue(nums, target)));
    }

    // return matching indexes
    public static int[] twoSumMap(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int complement = target - num;

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(num, i);
        }
        return new int[]{};
    }

    // return matching numbers (values)
    public static int[] twoSumValues(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            int complement = target - num;
            if (map.containsKey(complement)) {
                return new int[]{complement, num};
            }
            map.put(num, complement);
        }
        return new int[]{};
    }

    // return matching indexes
    public static int[] twoSumForLoop(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target)
                    return new int[]{i, j};
            }
        }
        return new int[]{};
    }

    // return matching numbers (values)
    public static int[] twoSumForValue(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target)
                    return new int[]{nums[i], nums[j]};
            }
        }
        return new int[]{};
    }
}


/*
 * output:
 * Using HashMap(Indexes): [4, 1]
 * Using HashMap(Values): [8, 7]
 * For loop indexes: [1, 4]
 * For loop values: [8, 7]
 * */