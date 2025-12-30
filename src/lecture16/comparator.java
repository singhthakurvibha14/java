package lecture16;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Student {
    int Roll_no;
    String name;

    public Student(int Roll_no , String name){
        this.name= name;
        this.Roll_no = Roll_no;
    }
//    public String tostring(){
//
//    }
}

class NameSorted implements Comparator<Student>{
    public int compare(Student s1 , Student s2){
        return s1.name.compareTo(s2.name);
    }
}

public class comparator {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student(1,"om"));
        list.add(new Student(1,"Ankit"));
        Collections.sort(list,new NameSorted());
        for(Student s:list){
            System.out.println(s.Roll_no + " " + s.name);
        }
    }

}
