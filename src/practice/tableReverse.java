package practice;

import java.util.Scanner;

public class tableReverse {
    public static void main(String[] args) {
        System.out.println("Enter n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int table;
        for(int i = 10 ; i>=0 ; i--){
            table=n*i;
            System.out.println(table);
        }
    }
}
