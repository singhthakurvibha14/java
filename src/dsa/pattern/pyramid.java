package dsa.pattern;

import java.util.Scanner;

public class pyramid {

//     {space , star , space }

//   1      | | | |*| | | |       {3,1,3}
//   2      | | |*|*|*| | |       {2,3,2}
//   3      | |*|*|*|*|*| |       {1,5,1}
//   4      |*|*|*|*|*|*|*|       {0,7,0}
//                                {n-i-1} | { 2*i-1 } | {n-i-1}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("n:");
        int n = sc.nextInt();
        for(int i = 0 ; i<n ; i++){
            for(int j = 0 ; j<n-i-1 ; j++){
                System.out.print(" ");
                }
            for(int j = 0 ; j<2*i-1 ; j++){
                System.out.print("+");

            }
            System.out.println();
        }
    }
}