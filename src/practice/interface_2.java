package practice;

interface samosa{
    void chutney();
    void allu();

}

class samosa_chat implements samosa{
    @Override
    public void allu() {
        System.out.println("allu ke bina maja nahi ayega");
    }

    @Override
    public void chutney() {
        System.out.println("meethi bali thodi jada");
    }
}

public class interface_2 {
    public static void main(String[] args) {
      samosa_chat sc=new samosa_chat();
      sc.allu();
      sc.chutney();
    }
}
