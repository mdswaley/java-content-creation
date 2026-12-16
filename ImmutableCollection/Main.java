package ImmutableCollection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> userIds = new ArrayList<>();

        userIds.add("@user101");
        userIds.add("@user105");
        userIds.add("@user110");
        userIds.add("@user115");
        userIds.add("@user120");

//        userIds.set(2, "@user107");

        List<String> uml = Collections.unmodifiableList(userIds);

        uml.set(2, "@user107");

        System.out.println(uml);

    }
}
