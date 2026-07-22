package arrays;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MissingNumbers {
    public static void main(String[] args) {

        int[] arr = {2, 3, 6, 9};


        System.out.println("Missing numbers using Stream: " + findMissingNumbers(arr));
        System.out.println("Missing numbers: " + getMissingNumbers(arr));
    }

    // using Stream API
    static List<Integer> findMissingNumbers(int[] numbers) {

        /*TreeSet<Integer> set = new TreeSet<>();
        for (int number : numbers) {
            set.add(number);
        }*/

        TreeSet<Integer> set = Arrays.stream(numbers)
                                     .boxed()
                                     .collect(Collectors.toCollection(TreeSet::new));

        return IntStream.rangeClosed(Collections.min(set), Collections.max(set))
                        .filter(n -> !set.contains(n))
                        .boxed()
                        .toList();
    }

    // using loop
    static List<Integer> getMissingNumbers(int[] arr) {
        // find min and max
        int min = Arrays.stream(arr)
                        .min()
                        .getAsInt();
        int max = Arrays.stream(arr)
                        .max()
                        .getAsInt();

        // put all element into a set for 0(1) lookup
        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }

        // check which number are missing in set
        List<Integer> missing = new ArrayList<>();
        for (int i = min; i <= max; i++) {
            if (!set.contains(i))
                missing.add(i);
        }
        return missing;
    }
}


/*
 * Missing numbers are: [4, 5, 7, 8]
 * */