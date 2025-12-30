package lecture10;

class Animal{
    void eat(){
        System.out.println("burger");
    }
}

class Dog extends Animal{
    void eat() {
        System.out.println("chamcham");
    }
        void data(){
            System.out.println("dog is strong");
        }

}

public class overwrite {
    public static void main(String[] args) {

        Animal s1 = new Dog();
        s1.eat();      //upper casting

        Dog s2=(Dog)s1;    //lower casting
        s2.data();

//        Dog d1 = new Dog();
//        d1.eat();
//        d1.data();
    }
}
