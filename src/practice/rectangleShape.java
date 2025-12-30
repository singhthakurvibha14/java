package practice;

import java.util.Scanner;

class Rectangle{
    int length;
    int breath;

    public int area(int length , int breath){
        int area = length*breath;
        return area;
    }

    public int perimeter (int length , int breath){
        int perimeter = 2*(length+breath);
        return perimeter;
    }

}

public class rectangleShape {
    public static void main(String[] args) {
        Rectangle R1 = new Rectangle();
        Scanner sc = new Scanner(System.in);
        System.out.println("length");
        int length = sc.nextInt();
        System.out.println("Breath");
        int breath = sc.nextInt();
        System.out.println("length : " + R1.area(length,breath));
        System.out.println("breath : " + R1.perimeter(length,breath));

    }
}
