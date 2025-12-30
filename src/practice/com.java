package practice;

import java.util.Scanner;

public class com {
    public static void main(String[] args) {
        System.out.println("Enter website: ");
        Scanner sc =new Scanner(System.in);

        String str = sc.nextLine();
        if(str.endsWith(".com")){
            System.out.println("this is commercial website");
        }
            else if(str.endsWith(".org")){
            System.out.println("this is organational website");

        }
            else{
            System.out.println("This is indian website");
        }
    }
}
