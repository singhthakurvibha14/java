package lecture21;



class MyThread extends Thread {
    public void run() {
        System.out.println(Thread.currentThread().getName());
        System.out.println("MULTI THREAD STARTED");
        for (int i = 0; i < 1; i++) {
            System.out.print(" pal ");
            try {
                Thread.sleep(500);
            } catch (Exception e) {
            }
        }       for (int i = 0; i < 1; i++) {
            System.out.print(" pal ");
            try {
                Thread.sleep(500);
            } catch (Exception e) {
            }
        }
        for (int i = 0; i < 1; i++) {
            System.out.print(" jeena ");
            try {
                Thread.sleep(500);
            } catch (Exception e) {
            }
        }
        for (int i = 0; i < 1; i++) {
            System.out.print(" mohaal \n");
            try {
                Thread.sleep(500);
            } catch (Exception e) {
            }
        }
    }
}
public class song_thread {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());
        MyThread t1 = new MyThread();
        t1.setName("MyThread");
        t1.start();
        try {
            t1.join();      // IF WE WANT THAT THE FIRST RUN FIRST BEFORE THE SECOND PROGRAM SO FOR THIS WE'LL USE ".join()" METHOD
        } catch (Exception e) {
        }
        for (int i = 0; i < 5; i++) {
            System.out.println(i + " main");
        }
    }
}
