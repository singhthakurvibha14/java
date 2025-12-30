package lecture8;

class Employee{
    void work(){
        System.out.println("SMART WORK");
    }
}
class Manager extends Employee{
    void AttendMeeting(){
        System.out.println("from 2 hour I am attending meeting");
    }
}

public class employ {
    public static void main(String[] args) {

        Manager m1= new Manager();
        m1.AttendMeeting();
        m1.work();

    }
}
