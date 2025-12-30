package practice;

abstract class Phone {
    abstract void on();
}

class SmartPhone extends Phone {
    @Override
    void on() {
        System.out.println("Turning on...");
    }
}

public class abstraction_karo {
    public static void main(String[] args) {
        Phone obj = new SmartPhone();
        obj.on();
    }
}

