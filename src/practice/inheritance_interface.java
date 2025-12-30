package practice;

interface sandwich{
    void cheese();
    void cabbage();
}
interface bread{
    void filling();
    void makeVeggi();
}

class double_sandwich implements sandwich,bread{
    public void cheese(){
        System.out.println("sabse phele cheese dalo that make it more tasty");
    }
    public void cabbage(){
        System.out.println("cabbage make it healthy");
    }
    public void filling(){
        System.out.println("make allu patty and in it between sandwich");
    }


    public void makeVeggi() {
        System.out.println("make mix veggie for it");
    }
}

public class inheritance_interface {
    public static void main(String[] args) {
     double_sandwich ds = new double_sandwich();
     ds.cabbage();
     ds.cheese();
     ds.makeVeggi();
     ds.filling();
    }
}
