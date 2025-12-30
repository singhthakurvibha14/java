package practice;

import java.lang.reflect.AccessFlag;
import java.util.Scanner;

public class sumRecursion {

    static int naturalSum(int n){
        if(n==1) return 1;
        return n + naturalSum(n-1);
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int sum=naturalSum(n);
        System.out.println(sum);
    }
}
