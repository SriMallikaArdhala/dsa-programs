package pack1;

class Parent {

    public void m2() {

        System.out.println("this parent m2 method");
    }

}

public class Employee {

    public void m1() {
        System.out.println("this employee m1 method");
    }

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.m1();

    }
}