package CollectionFramwork;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        list.add("Rahul");
        list.add("Alice");
        list.add("Binod");
        list.add("Danish");
        list.add("xyz");

        Iterator<String> itr = list.iterator(); // EMC = 4

        while (itr.hasNext()){
            String value = itr.next(); // modCount == expectedModCount

            if (value.equals("Binod")){
                list.remove(2);
            }

            System.out.println(value);
        }

        System.out.println(list);
    }
}
