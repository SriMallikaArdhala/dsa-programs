import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class HashSetDemo {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList();

        // LinkedHashSet<Integer> set = new LinkedHashSet<>();

        for (int i = 0; i <= 10; i++) {
            list.add(i);
        }
        list.add(6);
        list.add(-1);
        list.add(0);
        list.add(3);
        list.add(-7);

        System.out.println(list.size());
        HashSet<Integer> set = new HashSet(list);
        System.out.println(set.size());

        System.out.println(set);

    }
}