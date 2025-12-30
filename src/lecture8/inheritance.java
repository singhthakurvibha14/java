package lecture8;

import com.sun.security.jgss.GSSUtil;

class Animal{
    void eat(){
        System.out.println("pizza");
    }
}

class Dog extends Animal{
    void bark(){
        System.out.println("hello");
    }
}


public class inheritance {

    public static void main(String[] args) {

        Dog d1=new Dog();
        d1.bark();
        d1.eat();
    }
}
