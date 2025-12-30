package practice;

class parent{
    public void sunno(){
        System.out.println("kal atm card ka form bhar dina");
    }
    public void ha_aur(int a){
        System.out.println("bank detail ache se bharna");
    }
}
class child extends parent{

    public void ha_papa(){
        System.out.println("ha aj hi chali jyugi bank");
    }
    public void ha_aur(){
        System.out.println("ha papa");
    }



}

public class super_h {
    public static void main(String[] args) {
        child c1 =  new child();
        c1.ha_aur();
    }
}
