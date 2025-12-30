package practice;

abstract class telephone{
    abstract void ring();
    abstract void lift();
    abstract void disconnect();
}

class Smartphone{
    void ring(){
        System.out.println("pick the phone when it rings");
    }
    void lift(){
        System.out.println("before picking up you have to lift it");
    }
//    void diconnect(){
//        System.out.println("and if it is not important dont pick it up");
//    }

}

//in abstraction it is not neccessary to implement all class from abstract class


public class abstract_telephone {
    public static void main(String[] args) {

    }
}
