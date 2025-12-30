package dsa.pattern;

import java.util.Scanner;

public class pyramid_reverse
{
    //     {space , star , space }

//   1      |*|*|*|*|*|*|*|       {0,7,0}
//   2      | |*|*|*|*|*| |       {1,5,1}
//   3      | | |*|*|*| | |       {2,3,2}
//   4      | | | |*| | | |       {3,1,3}
//                                {n-1-i} | { 2*i-1 } | {n-1-i}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("n:");
        int n = sc.nextInt();
        for(int i = n ; i>=0 ; i--){
            for(int j = 0 ; j<=n-i-1 ; j++){
                System.out.print(" ");
            }
            for(int j = 2*i-1 ; j>0 ; j--){
                System.out.print("*");

            }
            System.out.println();
        }
    }

}
