package W3practice;

import java.util.Scanner;

public class reverseString {
    public static void main(String[] args) {
        System.out.println("The String is : ");

        Scanner sc = new Scanner(System.in);
        char[] letter  = sc.nextLine().toCharArray();

        for(int i = letter.length-1 ; i>=0 ; i--){
            System.out.print(letter[i]);
        }
    }
}
