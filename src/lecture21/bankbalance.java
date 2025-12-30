package lecture21;

class bank extends threads{
    int balance = 100;
    public void withdraw(int amt){
        System.out.println(Thread.currentThread().getName() + "checking the balance");
        if(balance >=amt ){
            System.out.println("withdraw");

        }
    }
}

public class bankbalance {
}
