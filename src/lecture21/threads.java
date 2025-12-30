package lecture21;

class Mythread extends Thread {
    public void run() {
        System.out.println(Thread.currentThread().getName());   //for viewing the name of the thread

        System.out.println("hehehehe");


        for (int i = 0; i < 5; i++) {
            System.out.println(i  + "-> hello");
        }

    }
}

public class threads {
public static void main(String[] args) {
    System.out.println(Thread.currentThread().getName()); //for the name you are currently in.

    Mythread t1 = new Mythread();

    t1.start();

    t1.setName("thread ka naam - hehehehe");     //change the name of above thread.


try{
    t1.join();  //it stop other file and on priortity first run the file who is with join
}
catch (Exception e){
    System.out.println(e);
}

    for(int i = 0 ; i<5 ; i++){
        System.out.println(i + "-> main");
    }
}
}
