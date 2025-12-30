package practice;

import java.util.Scanner;

public class fiboByRecursion {

    static int fibo(int n){
        if(n==0)
            return 1;
        return n+fibo(n-1);
    }
    public static void main(String[] args) {
        System.out.println("n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fibonacci = fibo(n);
        System.out.println(fibonacci);
    }
}
