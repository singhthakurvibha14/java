package lecture2;

import java.util.Scanner;

public class divisibleTest {
    public static void main(String[] args){
        System.out.println("Enter the value:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n%11==0 && n%5==0) {
            System.out.println("n is divisible by 5 and 11");

        }
        else {
            System.out.println("not divisible by 5 and 11");
        }
    }
}
