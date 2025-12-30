package practice;

import java.util.Scanner;

class Employee{
    String name;
    int salary;

    public void getSalary(){
        System.out.println("salary:");
        Scanner sc = new Scanner(System.in);
        int salary = sc.nextInt();
        System.out.println(salary);
    }
    public void getName(){
        System.out.println("name:");
        Scanner sc = new Scanner(System.in);
        int name = sc.nextInt();
        System.out.println(name);
    }

}

public class employKaBahikhta {
    public static void main(String[] args) {
        Employee E1 = new Employee();
        E1.getSalary();
        E1.getName();
    }
}
