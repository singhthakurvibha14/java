package practice;

import java.util.Scanner;

public class inputname {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("name:");
        String str = sc.nextLine();
        System.out.println("\"Dear "  + str + ","+" thanks a lot\"");

        //method 2

        String letter = "Dear <|name|> , Thanks a lot!";
        letter=letter.replace("<|name|>" , "vibha");
        System.out.println(letter);
    }
}
