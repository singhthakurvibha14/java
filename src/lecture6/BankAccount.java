package lecture6;

public class BankAccount {
    public static void main(){
       bankcustomer obj = new bankcustomer();
       obj.display();
       obj.withdraw();
       obj.deposite();
    }
}

class bankcustomer {
    String name="Lily";
    int bankbalance=250000;
    int AccNo=342803;
    int deposite=400000;
    int withdraw=70000;

    void deposite(){
        bankbalance=bankbalance+deposite;
        System.out.println("deposite " + bankbalance);
    }
    void withdraw(){
        bankbalance=bankbalance-withdraw;
        System.out.println("withdraw " + bankbalance);
    }
    void display(){
        System.out.println("name : " + name);
        System.out.println("bankbalance : " + bankbalance);
        System.out.println("AccNo : " +AccNo);

    }
}
