package practice;

import java.util.Scanner;

public class tax {
    public static void main(String[] args) {
        System.out.println("tax karo pay!!");
        int income;
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n>25 && n<50 ){
            System.out.println("TAX:");
        }
    }
}
