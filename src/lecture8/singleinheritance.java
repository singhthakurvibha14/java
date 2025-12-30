package lecture8;

class Shape{
    void draw(){
        System.out.println("circle");
    }
}

class Circle extends Shape{
    void CalculateArea(){
        float pi = 3.14f;
        int r=4;
        float area=pi*r*r;
        System.out.println(area);
    }
        }

public class singleinheritance {
    public static void main(String[] args) {

        Circle C = new Circle();
        C.CalculateArea();
        C.draw();

    }
}
