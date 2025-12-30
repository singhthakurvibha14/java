package lecture2;

import java.util.Scanner;

public class factorial {
    public static void main(){
        System.out.println("Enter the n:");
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        int f=1;
        for(int i =n ; i>=1; i--){
           f=f*i ;

        }
        System.out.println(f);
    }
}
