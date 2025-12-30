package practice;

class Employ{
    String name;
    int salary;

    public void print(){
        System.out.println(name);
        System.out.println(salary);
    }

}

public class classEmploy {
    public static void main(String[] args) {
        Employ E1= new Employ();
        E1.name="Vibha Singh Thakur";
        E1.salary=230000000;
        E1.print();
    }
}
