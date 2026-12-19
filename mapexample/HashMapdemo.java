package mapexample;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class HashMapdemo {
    public static void main(String[] args) {

        Employee e1 = new Employee(1, "keerthi", 10000);
        Employee e2 = new Employee(2, "suresh", 20000);
        Employee e3 = new Employee(3, "balu", 30000);
        HashMap<Integer, Employee> hm = new HashMap<>();

        hm.put(e1.getId(), e1);
        hm.put(e2.getId(), e2);
        hm.put(e3.getId(), e3);

        Set<Entry<Integer, Employee>> set = hm.entrySet();
        Iterator<Entry<Integer, Employee>> itr = set.iterator();
        while (itr.hasNext()) {
            Entry<Integer, Employee> entry = itr.next();
            System.out.println("{" + entry.getKey() + " ," + entry.getValue() + "}");
        }

        System.out.println(hm.entrySet());

    }
}
