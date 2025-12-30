package lecture17;

import java.util.LinkedHashSet;

public class linkedhast {
    public static void main(String[] args) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        set.add(20);
        set.add(40);
        set.add(60);
        set.add(80);
        set.add(100);

        System.out.println(set);
    }
}
