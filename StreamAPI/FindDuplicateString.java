package StreamAPI;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Find the duplicate cities from a List using Stream API.
 * */
public class FindDuplicateString {
    public static void main(String[] args) {

        List<String> cities = Arrays.asList("Delhi", "Mumbai", "Pune",
                "Delhi", "Bangalore", "Mumbai", "Chennai", "Pune"
        );

        Set<String> set = new HashSet<>();

        cities.stream()
                .filter(city -> !set.add(city))
                .forEach(p -> System.out.println(p));



    }
}
