package practice;

import java.util.Scanner;

public class percentage {
    public static void main() {
        int total=500;
        int sum=0;
       float percentage;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks :");
        for(int i=0 ; i<5 ; i++){
            int marks = sc.nextInt();
            sum=sum+marks;
        }
        System.out.println("sum : " + sum);
        percentage=sum*100/500;
        System.out.println("percentage : " + percentage);
    }
}
