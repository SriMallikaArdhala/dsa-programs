package mapexample;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public class MapDemo {
    public static void main(String[] args) {
        HashMap hm = new HashMap();
        hm.put(1, "keerthi");
        hm.put(2, "suresh");
        hm.put(1, "balu");

        // hm.put("kavya", 1);
        // hm.put("teja", 2);
        // hm.put(null, null);
        // hm.put("kavya", null);
        // hm.put(null, "keerthi");

        System.out.println(hm);

        // methods of map
        // System.out.println(hm.get(1)); // 1 is key and returns value balu
        // System.out.println(hm.get("kavya")); // "kavya" is key and returns value null
        // System.out.println(hm.containsKey(2));// boolean value returns true
        // System.out.println(hm.containsValue("keerthi")); // boolean value returns
        // false
        // System.out.println(hm.isEmpty());
        // System.out.println(hm.keySet());
        // System.out.println(hm.values());
        // System.out.println(hm.entrySet());
        System.out.println(hm.remove(2));
        // System.out.println(hm.size());
        // System.out.println(hm.replace(1, "keerthi", "suresh"));
        // System.out.println(hm.getOrDefault(11, "satya"));

        Set<Entry<Integer, String>> set = hm.entrySet();
        Iterator<Entry<Integer, String>> itr = set.iterator();
        while (itr.hasNext()) {
            Entry<Integer, String> entry = itr.next();
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

    }
}
