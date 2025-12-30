package practice;

import java.util.Scanner;

public class leapYear {
    public static void main(String[] args) {
        System.out.println("enter a:");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a==366){
            System.out.println("leap year");
        }
        else{
            System.out.println("not a leap year");
        }
    }
}
