package lecture6;

public class rectangle {
    public static void main(){
    area obj = new area();
    obj.display();

    }
}
class area{
    int length = 4;
    int breath = 5;
    void display(){
        System.out.println("area of rectangle:"+length*breath);
        System.out.println("perimeter of rectangle:"+ 2*(length+breath));

    }
}