package practice;

abstract class pen{
    abstract void refill();
    abstract void nip();
}

class fountain extends pen {
    void refill(){
        System.out.println("fountain pen refill");
    }
    void change_refill(){
        System.out.println("put ink pot refill in fountain pen refill");
    }
    void nip(){
        System.out.println("now use fountain pen nip");
    }
}

public class abstract_pen {
    public static void main(String[] args) {
        fountain f1 = new fountain();
        f1.refill();
        f1.change_refill();
        f1.nip();
    }
}
