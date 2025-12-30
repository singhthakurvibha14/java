package practice;

import java.util.Scanner;

public class greeting {
    public static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("name:");
        String str = sc.nextLine();
        System.out.println("Hello! "+ str + " have a nice day");
    }
}
