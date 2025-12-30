package lecture10;

abstract class Fruit{
    abstract void taste();
    void eat(){
        System.out.println("make you healthy");
    }
}

class mango extends Fruit{
    void taste(){
        System.out.println("eat mango");
    }


}

public class abstractAnimal {
    public static void main(String[] args) {
        mango m1=new mango();
        m1.taste();
        m1.eat();
    }


}
