package lecture22;

import java.lang.reflect.Array;
import java.util.*;

public class arrayList_fun {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(50);
        list.add(60);
        list.add(70);
        list.add(80);
        list.add(90);
        list.add(100);

        List<Integer> res = list.stream().filter(n->n>60).toList(); //in this we give the condition

        List<Integer> mapres = list.stream().map(n->n*2).toList();

        int data = list.stream().reduce(0 , (a,b) ->a+b);

        System.out.println(data);

        List<Integer> skip = list.stream().skip(3).toList();

        System.out.println(skip);

        List<Integer> limit = list.stream().limit(3).toList();

        System.out.println(limit);


    }
}
