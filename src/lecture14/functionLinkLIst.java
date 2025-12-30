package lecture14;

import java.util.LinkedList;

public class functionLinkLIst {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(2);
        list.add(4);
        list.add(6);
        list.add(8);

        System.out.println(list);

//__________________________________
//       UPDATE LINKLIST
//__________________________________

        int first= list.set(0,23);
        System.out.println(list);

//__________________________________
//       Add first
//__________________________________
        list.addFirst(5);
        System.out.println(list);

//__________________________________
//       Add last
//__________________________________

        list.addLast(45);
        System.out.println(list);

//___________________________________
//
//___________________________________



//_____________________________________
//
//_____________________________________

    }
}
