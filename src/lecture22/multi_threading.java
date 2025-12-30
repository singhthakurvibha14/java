package lecture22;

class hii_Thread implements Runnable{
    @Override
    public void run() {
        System.out.println("hello");
    }
}

public class multi_threading {
  public static void main(String[] args) {
     hii_Thread HT = new hii_Thread();
     Thread t1 = new Thread(HT);
     t1.start();
    }
}
