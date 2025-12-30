package practice;

import java.util.Scanner;

class square{
    int length;
    int breath;

    public int area(int length , int breath){
        int area = length*breath;
        System.out.println("length:");
       return area;

    }
    public int perimeter(int length , int breath){
        int perimeter = 4*length;
        System.out.println("perimeter:");
        return perimeter;
    }
}

public class squareShape {
    public static void main(String[] args) {

        square s1 = new square();
        Scanner sc = new Scanner(System.in);
        System.out.println("breath");
        int breath = sc.nextInt();
        System.out.println("length");
        int length = sc.nextInt();

        System.out.println(s1.area(length,breath));
        System.out.println(s1.perimeter(length , breath));

    }
}
