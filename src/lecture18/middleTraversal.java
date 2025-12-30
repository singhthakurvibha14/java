package lecture18;

import java.util.ArrayList;
import java.util.ListIterator;

public class middleTraversal {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);

        int n = list.size();
        int m = n / 2;

        ListIterator<Integer> it = list.listIterator();

        while (it.hasNext() && it.nextIndex() <= m) {
         int value=it.next();
            System.out.println(value);

        }

        while(it.hasPrevious() && it.nextIndex()<=m){
            int x = it.previous();
            System.out.println(x);
        }
    }
}
