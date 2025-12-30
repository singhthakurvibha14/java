package practice;

import java.util.Scanner;

public class sum_of_digit {
    public static void main(String[] args) {
        System.out.println("num:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum=0;

            int p = num % 10;
            int value=num/10;
            sum=p+value;
            System.out.println(sum);




    }

}
