package lecture2;

import java.util.Scanner;

public class divisibleBy3 {
    public static void main(){
        System.out.println("Enter the value of n:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n%3==0){
            System.out.println("divisible by 3");
        }
        else{
            System.out.println("not divisible by 3");
        }
    }
}
