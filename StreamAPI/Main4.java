package StreamAPI;

public class Main4 {
    public static void main(String[] args) {
        String str = "aabbcde";

        Character res = str.chars() // ascii value
                .mapToObj(c -> (char) c) // return = {a, a, b, b, c, d, e}
                .filter(ch -> str.indexOf(ch) == str.lastIndexOf(ch))
                .findFirst()
                .get();

        System.out.println(res);

    }
}
