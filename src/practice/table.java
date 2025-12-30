package practice;

import java.util.Scanner;

public class table {
    public static void main(String[] args) {
        System.out.println("Enter n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int table;
        for(int i = 1 ; i<=10 ; i++){
            table=n*i;
            System.out.println(table);
        }
    }
}
