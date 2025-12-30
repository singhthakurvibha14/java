package lecture13;

class parent{
   final void show(){
        System.out.println("college jao :");
    }
}
class child extends parent{
    void ha(){
        System.out.println("mujhe ghar jana h");
    }
}

public class finalll {
    public static void main(String[] args) {
        parent p1 = new child();
        p1.show();

    }
}
