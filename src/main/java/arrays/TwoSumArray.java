package arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumArray {
    public static void main(String[] args) {

        int[] nums = {2, 8, 10, 15};
        int target = 23;

        long startTime = System.nanoTime();
        System.out.println(Arrays.toString(twoSumForLoop(nums, target)));
        long endTime = System.nanoTime();
        System.out.println(endTime - startTime + " nanoseconds");
    }

    public static int[] twoSumMap(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            Integer cIndex = map.get(nums[i]);
            if (cIndex != null)
                return new int[]{i, cIndex};
            map.put(target - nums[i], i);
        }
        return nums;
    }

    public static int[] twoSumForLoop(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target)
                    return new int[]{i, j};
            }
        }
        return new int[]{};
    }
}


/*
 * output:
 * [1, 2]
 * */