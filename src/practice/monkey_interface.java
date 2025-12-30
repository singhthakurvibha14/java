package practice;

//making an interface which is essential to implements in which it is called

interface BasicAnimal{
    void eat();
    void sleep();
}
//making monkey class

class monkey{
    public void jump(){
        System.out.println("monkey make a jump");
    }
    public void bite(){
        System.out.println("monkey bites in anger");
    }
}

class Human extends monkey implements BasicAnimal{

    public void eat(){
        System.out.println("human eat food ");
    }
    public void sleep(){
        System.out.println("human sleep as other");
    }

    public void jump(){
        System.out.println("monkey make a jump");
    }
    public void bite(){
        System.out.println("monkey bites in anger");
    }
    public void mad(){
        System.out.println("monkey are mad on people ");
    }

}

public class monkey_interface {
    public static void main(String[] args) {

        Human h1 = new Human();
        h1.bite();
        h1.eat();
        h1.jump();
        h1.sleep();


        //POLYMORPHISM

        monkey m1 = new Human();
       // m1.mad  -->  cannot use mad method as mad is the method of human and we are using monkey


    }
}
