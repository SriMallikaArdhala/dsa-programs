package hashset;

import java.util.HashSet;

public class HashDemo {
    public static void main(String[] args) {

        Employee e1 = new Employee(1, "keerthi", 10000);
        Employee e2 = new Employee(2, "surya", 20000);
        Employee e3 = new Employee(3, "balu", 30000);
        Employee e4 = new Employee(4, "kavya", 40000);
        Employee e5 = new Employee(5, "teja", 50000);
        Employee e6 = new Employee(5, "teja", 50000);

        HashSet<Employee> set = new HashSet<>();
        set.add(e1);
        set.add(e2);
        set.add(e3);
        set.add(e4);
        set.add(e5);
        set.add(e6);

        for (Employee e : set) {
            System.out.println(e);
        }

    }

}
