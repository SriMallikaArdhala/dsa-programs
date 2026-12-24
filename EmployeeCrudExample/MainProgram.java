package EmployeeCrudExample;

import EmployeeCrudExample.Employee;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Set;
import java.util.Iterator;
import java.util.Map.Entry;

public class MainProgram {
    public static void main(String[] args) {

        HashMap<Integer, Employee> employeeMap = new HashMap<>();

        int employeeId = 100;

        while (true) {
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. View Employee by id");
            System.out.println("4. Delete Employee by id");
            System.out.println("5. Get all Employees");

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter Employee Name: ");
                    String name = sc.next();
                    System.out.println("Enter Employee Salary: ");
                    int salary = sc.nextInt();
                    System.out.println("Enter Employee Address: ");
                    String address = sc.next();
                    System.out.println("Enter Employee Email: ");
                    String email = sc.next();

                    Employee employee = new Employee(name, salary, address, email);
                    employeeMap.put(++employeeId, employee);
                    System.out.println("Employee added with ID: " + employeeId);

                    break;

                case 2:
                    System.out.println("Enter Employee ID to view: ");
                    int viewId = sc.nextInt();

                    System.out.println("Enter employee name: ");
                    String newName = sc.next();
                    System.out.println("Enter employee salary: ");
                    int newSalary = sc.nextInt();
                    System.out.println("Enter employee address: ");
                    String newAddress = sc.next();
                    System.out.println("Enter employee email: ");
                    String newEmail = sc.next();

                    Employee updatedEmployee = new Employee(newName, newSalary, newAddress, newEmail);

                    employeeMap.put(viewId, updatedEmployee);
                    System.out.println("Employee updated with ID: " + viewId);

                    break;

                case 3:
                    System.out.println("Enter Employee ID to view: ");
                    int viewId2 = sc.nextInt();
                    Employee emp = employeeMap.get(viewId2);
                    System.out.println(emp);
                    break;

                case 4:
                    System.out.println("Enter emp id to delete");
                    int deleteId = sc.nextInt();
                    employeeMap.remove(deleteId);
                    System.out.println("Employee deleted with ID: " + deleteId);
                    break;

                case 5:
                    System.out.println("All Employees:");
                    Set<Entry<Integer, Employee>> entrySet = employeeMap.entrySet();
                    Iterator<Entry<Integer, Employee>> iterator = entrySet.iterator();
                    while (iterator.hasNext()) {
                        Entry<Integer, Employee> entry = iterator.next();
                        System.out.println("Employee ID: " + entry.getKey() + ", " + entry.getValue());
                    }
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");

            }
        }

    }
}
