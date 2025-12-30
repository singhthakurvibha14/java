package practice;

import javax.swing.*;

public class twoArrSum {
    public static void main(String[] args) {
        int [][] arr1={{1,2,3},{4,5,6}};
        int [][] arr2={{1,2,3},{4,5,6}};

        int [][]sumArr = {{0,0,0},{0,0,0}};

        for(int i=0 ; i<arr1.length ; i++){   //row number of line
            for(int j=0 ; j<arr1[i].length ; j++){
                sumArr[i][j]= arr1[i][j]+arr2[i][j];
                System.out.print(sumArr[i][j]+" ");
            }
            System.out.println("");
        }

    }
}
