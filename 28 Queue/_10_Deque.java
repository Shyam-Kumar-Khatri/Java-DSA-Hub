import java.util.*;

public class _10_Deque {

    public static void main(String args[]) {
        Deque<Integer> d = new LinkedList<>();

        d.addFirst(1);
        d.addLast(2);
        d.addFirst(3);
        d.addLast(4);

        System.out.println(d);

        d.removeLast();

        System.out.println(d);

        d.removeFirst();

        System.out.println(d);
        System.out.println("first el:- " + d.getFirst());
        System.out.println("last el:- " + d.getLast());
    }
}
