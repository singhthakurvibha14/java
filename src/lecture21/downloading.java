package lecture21;


    class HelloThread extends Thread {
        public void run() {
            System.out.println(Thread.currentThread().getName());   //for viewing the name of the thread

            for (int i = 0; i < 6; i++) {
                System.out.println("Downloading....." + (i*20) + "%");

                try{
                    Thread.sleep(2000);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }

        }
    }

    public class downloading {
        public static void main(String[] args) {

            HelloThread t1 = new HelloThread();

            t1.start();

            t1.setName("roy thread");


        }

    }


