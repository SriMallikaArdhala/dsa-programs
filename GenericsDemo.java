import java.util.*;

public class GenericsDemo {
    public static void main(String[] args) {

        ArrayList<String> al = new ArrayList<>();
        al.add("Keerthi");
        al.add("surya");
        al.add("balu");
        al.add("kavya");
        al.add("teja");
        System.out.println(al);

        // for(String o:al){
        // System.out.println(o);
        // }

        // Iterator<String> itr = al.iterator();
        // while (itr.hasNext()) {
        // // System.out.println(itr.next());
        // if (itr.next().contains("balu")) {
        // itr.remove();
        // }
        // }
        // for (String str : al) {
        // System.out.println(str);
        // }

        ListIterator<String> lt = al.listIterator();
        while (lt.hasNext()) {
            if (lt.next().contains("keerthi")) {
                lt.set("suresh");
            }
        }
        for (String str : al) {
            System.out.println(str);
        }

        while (lt.hasPrevious()) {
            if (lt.previous().contains("surya")) {
                lt.remove();
            }
        }
        for (String str : al) {
            System.out.println(str);
        }

    }
}
