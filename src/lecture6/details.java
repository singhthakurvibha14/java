package lecture6;

public class details {
    public static void main(){
        Student obj=new Student();
        obj.display();
    }
}
class Student{
    String name="Cindrella";
    int roll_no= 54;
    int marks=97;

    void display(){
        System.out.println(name);
        System.out.println(roll_no);
        System.out.println(marks);
    }
}
