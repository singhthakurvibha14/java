package practice;

//check weather the loop is sorted or not

import java.util.Arrays;

public class sortLoop {
    public static void main(String[] args) {
    int []arr={10,45,23,4,34,53};

    Arrays.sort(arr);
     for(int element:arr){
         System.out.print(element+" ");
     }
    }
}
