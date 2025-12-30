package W3practice;

import java.util.Scanner;

public class tableOf8 {
    public static void main(String[] args) {
        System.out.println("n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int table;
        for(int i = 1 ; i<=10 ; i++ ){
            table=i*n;
            System.out.println(n + " x " + i + " = " + table);
        }
    }
}
