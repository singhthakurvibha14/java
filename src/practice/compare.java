package practice;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class compare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("a:");
        int a = sc.nextInt();
        System.out.println("b:");
        int b = sc.nextInt();

        //doing comparision

        if(a != b){
            System.out.println(a + "!=" + b );
            System.out.println(a + " is not equal to " + b);
        }
         if (a>b){
            System.out.println(a + ">" + b );
            System.out.println( a + " is greater than " + b);
        }
        if(a<b){
            System.out.println(a + "<" + b );
            System.out.println( a +  " is smaller than " +b);

            }
    }
}
