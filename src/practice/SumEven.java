package practice;

import java.util.Scanner;

public class SumEven {
    public static void main(String[] args) {
        System.out.println("Enter n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int i = 0;
        while(i<=n){
            if(i%2==0){
                sum=sum+i;
            }
            i++;
        }
        System.out.println(sum);
    }
}
