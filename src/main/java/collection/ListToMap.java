package collection;

import java.util.*;
import java.util.stream.Collectors;

public class ListToMap {
    public static void main(String[] args) {

        List<String> names = List.of("Bob", "Emma", "Steve", "Emma", "Alice", "Sophia");

        Map<String, Integer> namesLength = names.stream()
                                                .filter(Objects::nonNull)
                                                .collect(Collectors.toMap(name -> name,
                                                                          String::length,
                                                                          (existing, replace) -> existing));

        System.out.println(namesLength);
    }
}
