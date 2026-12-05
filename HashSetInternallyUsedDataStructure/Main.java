package HashSetInternallyUsedDataStructure;

import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>(64);

        for (int i = 0; i < 9; i++) {
            set.add(1 + (i * 64));
        }

        System.out.println(set);
    }
}
