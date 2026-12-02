package hashcollision;

import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>(4);

        set.add("Aa");
        set.add("BB");
        set.add("Hello");
        set.add("World");

        System.out.println(set.size());
    }
}
