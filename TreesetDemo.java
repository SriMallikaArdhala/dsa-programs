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

    }
}
