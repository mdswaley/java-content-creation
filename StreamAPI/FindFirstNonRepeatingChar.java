package StreamAPI;

public class FindFirstNonRepeatingChar {
    public static void main(String[] args) {
        String s = "accadbb";

        Character res = s.chars() // give Integer value (ascii value)
                .mapToObj(c -> (char) c) // convert to Stream<Character>
                .filter(ch -> s.indexOf(ch) == s.lastIndexOf(ch)) // check if first and last index are same. Then non-repeating character
                .findFirst() // first value
                .orElse(null); // findFirst returning Optional

        System.out.println(res);
    }
}
