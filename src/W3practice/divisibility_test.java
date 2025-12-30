package W3practice;

import java.util.Scanner;

public class divisibility_test {
    public static void main(String[] args) {
        System.out.println("n : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println("divisible by 3 :");
        for(int i = 1 ; i<=n ; i++){
            if(i%3==0){
                System.out.print(i + " ");
            }

        }
        System.out.println("");

        System.out.println("\ndivisible by 5 :");
        for(int i = 1 ; i<=n ; i++){
            if(i%5==0){
                System.out.print(i + " ");
            }

        }

        System.out.println("\n\ndivisible by 3 and 5 :");
        for(int i = 1 ; i<=n ; i++){
            if(i%5==0 && i%3==0){
                System.out.print(i + " ");
            }

        }

    }
}
