package StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Find the second-highest salary of employees using Stream API?
 * */
public class Main {
    public static void main(String[] args) {
        List<Integer> empSalaries = Arrays.asList(25000, 30000, 35000,
                45000, 28000, 45000, 39000,
                55000, 22000, 25000);


        empSalaries.stream()
                .distinct()
                .sorted((a, b) -> b - a)
                .skip(1)
                .limit(1).forEach(p -> System.out.println(p));

    }
}
