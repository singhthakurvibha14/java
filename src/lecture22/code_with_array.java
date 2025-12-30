package lecture22;

import java.util.ArrayList;
import java.util.List;

public class code_with_array {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);
        list.add(11);
        list.add(12);
        List<Integer> res = list.stream().filter(n->n%2 != 0 && n>5 ).toList();
        System.out.println(res);

        int data = list.stream().reduce(0 , (a,b) ->a+b);

        System.out.println(data);
    }
}
