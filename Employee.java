import java.util.Scanner;

public class Employee {

    public void displayEmployee() {
        System.out.println("Employee name is Mallika.");
        System.out.println("Employee address is Hyd");
        System.out.println("Employee Salary is : 20000");
    }

    public void display(int empId, String empName) {
        System.out.println("employee id:" + empId);
        System.out.println("Emp name:" + empName);

    }

    public double displayAnnualSalary(int salary) {
        return 12 * salary;
    }

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.displayEmployee();
        System.out.println("-------------");
        emp.display(1, "Mallika");
        System.out.println("-------------");
        System.out.println("annaul salary:" + emp.displayAnnualSalary(20002));

    }
}