package practice;

import java.util.Scanner;

public class recursion {

    static int fact(int x){
        if(x==1){
            return 1;
        }
        return x*fact(x-1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("x:");
        int x = sc.nextInt();
        int factorial= fact(x);
        System.out.println("factorial:" + factorial);
    }
}
