package map_and_flatmap;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<List<Integer>> numbers = List.of(
                List.of(1, 2),
                List.of(3, 4),
                List.of(5, 6)
        );

        List<Integer> result = numbers.stream()
                .flatMap(list -> list.stream()) // [1, 2, 3, 4, 5, 6]
                .map(e -> e * 2)
                .toList();

        System.out.println(result);
    }
}
