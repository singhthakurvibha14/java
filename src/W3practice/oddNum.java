package W3practice;

import java.util.Scanner;

public class oddNum {
    public static void main(String[] args) {
        System.out.println("n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0 ; i<=n ; i++){
            if(i%2 !=0){
                System.out.print(i + " ");
            }
        }

    }
}
