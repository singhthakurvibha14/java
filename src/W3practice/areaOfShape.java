package W3practice;

import java.util.Scanner;

//public class areaOfShape {
//    public static void main(String[] args) {
//        System.out.println("n:");
//        Scanner sc = new Scanner(System.in);
//        double n = sc.nextDouble();
//        System.out.println("area of circle:" + 3.14*n*n );
//        System.out.println("perimeter of circle:" + 2 * 3.14 * n);
//
//
//    }
//}
//
//________________________________________
//      Area and Perimeter Rectangle
//________________________________________


public class areaOfShape {
    public static void main(String[] args) {
        System.out.println("n:");
        Scanner sc = new Scanner(System.in);
        double length = sc.nextDouble();
        double breath = sc.nextDouble();
        System.out.println("area of rectangle:" + length*breath);
        System.out.println("perimeter of circle:" + 2 * length + breath);


    }
}


