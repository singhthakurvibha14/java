package lecture14;

import java.util.ArrayList;

public class functionArrayList {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(6);
        list.add(9);
        list.add(12);

// ______________________________
// ACCESS ELEMENTS
// ______________________________

       int first= list.get(3);

        System.out.println(first);

//________________________________
//      UPDATE MODIFY
//________________________________
        list.set(2,99);              //to set value
        System.out.println(list);

//_________________________________
//      SEARCH OPERATION
//_________________________________

        boolean exist = list.contains(30);
        int idx1 = list.indexOf(100);
        int idx2 = list.lastIndexOf(100);
        System.out.println(idx1);

//_________________________________
//        SIZE & EMPTY
//_________________________________

        int size = list.size();
        boolean isEmpty = list.isEmpty();
        System.out.println(isEmpty);

//_________________________________
//       LOOP / ITERATE
//_________________________________

//      1.
        for(int i = 0 ; i< list.size();i++){
            System.out.print(list.get(i) + " ");
        }
//      2.
        for(int num : list){
            System.out.print(num+" ");
        }








    }
}
