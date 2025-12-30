package W3practice;

import java.util.Scanner;

public class average3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("a:");
        int a = sc.nextInt();
        System.out.println("b:");
        int b = sc.nextInt();
        System.out.println("c:");
        int c = sc.nextInt();
        double average = a+b+c/3 ;
        System.out.println("average:" + average);
    }
}


