package lecture18;

import java.util.ArrayList;
import java.util.ListIterator;

public class target {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(20);
        list.add(10);
        list.add(5);
        list.add(14);
        list.add(3);
        list.add(4);
        int target = 14;

        ListIterator<Integer> it = list.listIterator();

        while(it.hasNext()){
            int value = it.next();
            if(value==target){
                break;
            }
            System.out.println(value);


        }
        while(it.hasPrevious()){
            int value = it.previous();
            System.out.println(value);
        }


    }
}
