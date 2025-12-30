package dsa.pattern;

import java.util.Scanner;

public class pattern_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("n:");
        int n = sc.nextInt();
        for (int i = 0 ; i<n ; i++){
            for(int j = 0 ; j<i ; j++){

                System.out.print(i + " " );
            }
            System.out.println(" ");
        }
    }
}
