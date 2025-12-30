package lecture17;

import java.util.HashSet;

public class common {
    public static void main(String[] args) {
        int [] arr={1,2,34,5,3};
        int [] arr1={2,6,7,89,7};

        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> result = new HashSet<>();

        for(int x:arr){
            set.add(x);
        }

        for(int y: arr1){
            if(set.contains(y)){
                System.out.println(result);
            }
        }


    }
}
