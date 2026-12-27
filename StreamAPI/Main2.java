package StreamAPI;

import java.util.Arrays;
import java.util.List;

public class Main2 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        numbers.stream()
                .filter(n -> {
                    System.out.println("Filtering: " + n);
                    return n > 20;
                })
                .map(n -> {
                    System.out.println("Mapping: " + n);
                    return n * 2;
                }).forEach(p -> System.out.println(p));
    }
}
