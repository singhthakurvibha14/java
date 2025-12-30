package practice;

import java.util.Scanner;

public class insert {
    public static void main() {
        Scanner sc=new Scanner(System.in);  //insert the number
        System.out.println("enter a: ");
        int a = sc.nextInt();
        System.out.println("enter b: ");
        int b = sc.nextInt();
        int sum=0;
        sum=a+b;
        System.out.println("sum:"+ sum);
    }
}
