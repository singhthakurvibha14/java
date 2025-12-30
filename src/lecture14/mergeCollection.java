package lecture14;

import java.util.*;              //we can use ArrayList in place of *
                                 //as if we use Array list it take input of array only

public class mergeCollection {
    public static void main(String[] args) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        list1.add(3);
        list1.add(10);
        list2.add(20);
        list2.add(30);
        list1.addAll(list2);
        System.out.println(list1);

    }
}
