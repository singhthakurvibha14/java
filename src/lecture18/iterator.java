package lecture18;

import java.util.ArrayList;
import java.util.Iterator;

public class iterator {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);

        Iterator<Integer> it = list.iterator();
        while(it.hasNext()){
            int value = it.next();

            if(value==4){
                it.remove();
            }

        }
        System.out.println(list);
    }
}
