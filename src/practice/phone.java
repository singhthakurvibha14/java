package practice;

class cellphone{
    public void print(){
        System.out.println("vibrating");
        System.out.println("ringing");
        System.out.println("whatsapp");
    }
}

public class phone {
    public static void main(String[] args) {
        cellphone C1 = new cellphone();
        C1.print();
    }
}
