package practice;

class mollo extends Thread{
    @Override
    public void run() {
        while(true) {
            System.out.println("good morning");
            System.out.println("welcome");
        }
    }
}

public class multi_thread {
    public static void main(String[] args) {
        mollo m1 = new mollo();
        m1.start();
    }
}
