package lecture10;

abstract class Shape{
    abstract void area();

}

class Circle extends Shape{
    void area(){
        System.out.println("area of circle is : 3.14 * r * r");
    }
}
class Rectangle extends Shape{
    void area(){
        System.out.println("length * breath");
    }
}

public class shape {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        r1.area();
    }
}
