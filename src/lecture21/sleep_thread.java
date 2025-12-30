package lecture21;

    class Miiithread extends Thread {
        public void run() {
            System.out.println(Thread.currentThread().getName());   //for viewing the name of the thread

            for (int i = 0; i < 2; i++) {
                System.out.print( "hello ");

                try{
                    Thread.sleep(2000);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }

            for (int i = 0; i < 1; i++) {
                System.out.println( "you are mad");

                try{
                    Thread.sleep(2000);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }

        }
    }

public class sleep_thread {
        public static void main(String[] args) {

            Miiithread t1 = new Miiithread();

            t1.start();

            t1.setName("roy thread");


        }

}
