package lecture18;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class itertor2 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);

        ListIterator<Integer> it = list.listIterator();

        while(it.hasNext()){
            int value = it.next();

            if(value==4){
                it.remove();
            }

        }
        System.out.println( "forward : " + list);

        System.out.println("backward : ");
        while(it.hasPrevious()){
            int value = it.previous();
            System.out.println(value);

        }




    }
}
