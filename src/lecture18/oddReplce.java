package lecture18;

import java.util.ArrayList;
import java.util.ListIterator;

public class oddReplce {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);

        ListIterator<Integer> it = list.listIterator();

        while(it.hasNext()){
            int value = it.next();
            if(value %2 != 0){
                it.set(-1);
            }
        }

        System.out.println(list);



    }
}
