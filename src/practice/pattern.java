package practice;

import java.util.Scanner;

public class pattern {
    public static void main(String[] args) {
        System.out.println("Enter n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=n ; i>=0 ; i--){
            for (int j=i ; j>0 ; j--){
                System.out.print("* ");
            }
            System.out.print("\n");
        }
    }
    }

