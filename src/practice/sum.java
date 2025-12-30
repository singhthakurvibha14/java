package practice;

import java.awt.desktop.ScreenSleepEvent;
import java.sql.SQLOutput;
import java.util.Scanner;

public class sum {
    public static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("a:");
        int a=sc.nextInt();
        System.out.println("b:");
        int b= sc.nextInt();
        System.out.println("c:");
        int c= sc.nextInt();
        int sum=0;
        sum=a+b+c;
        System.out.println("sum" + sum);
    }
}
