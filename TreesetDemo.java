import java.util.TreeSet;

public class TreesetDemo {
    public static void main(String[] args) {
        TreeSet<String> ts = new TreeSet<>();
        ts.add("keerthi");
        ts.add("suresh");
        ts.add("balu");
        ts.add("kavya");
        ts.add("teja");

        System.out.println(ts);
        System.out.println(ts.descendingSet());

        // set methods
        System.out.println(ts.first());
        System.out.println(ts.last());
        System.out.println(ts.size());
        System.out.println(ts.isEmpty());
        System.out.println(ts.contains("keerthi"));
        System.out.println(ts.remove("keerthi"));

    }
}
