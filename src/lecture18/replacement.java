package lecture18;

import java.util.ArrayList;
import java.util.ListIterator;

public class replacement {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(-1);
        list.add(4);
        list.add(-7);
        list.add(3);
        list.add(-2);

        ListIterator<Integer> it = list.listIterator();

        while(it.hasNext()){
            int value = it.next();
            if(value <= 0){
                it.set(value*-1);
            }
        }

        System.out.println(list);

    }
}
