package practice;

import java.util.Scanner;

class Employe{
    String name;
    int salary;

    public int getSalary(){
        System.out.println("salary:");
        return salary;
    }
    public String getName(){
        System.out.println("name:");
        return name ;
    }

}

public class EmployKaInput {
    public static void main(String[] args) {
        Employe E1 = new Employe();
        E1.salary = 230000;
        E1.name = "Vibha Singh Thakur";
        System.out.println(E1.getName());
        System.out.println(E1.getSalary());


    }
}