package practice;

import java.util.Scanner;

public class breakloop {
    public static void main(String[] args) {
        System.out.println("enter n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i= 0 ; i<=n ; i++ ){
            if(i==3){
                System.out.println("404 thoda sa error");
                break;
            }
            System.out.println(i);
        }
    }
}
