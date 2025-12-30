package lecture18;

import java.util.ArrayList;
import java.util.ListIterator;

public class add_itreator {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);

        ListIterator<Integer> it = list.listIterator();
        while (it.hasNext()){
            int value = it.next();
            if(value==7){
                it.set(10);
            }

        }
        System.out.println(list);
    }
}
