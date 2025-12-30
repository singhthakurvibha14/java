package lecture17;

import java.util.HashSet;

public class duplicate_finding {


        public static void main(String[] args) {

            int []arr = {1,2,3,1};

            HashSet<Integer> set = new HashSet<>();
            for(int x:arr){
                if(set.contains(x)){
                    System.out.println(true);
                }
                set.add(x);
                System.out.println(false);

            }

            System.out.println(set);
        }
    }


