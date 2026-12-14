import java.util.*;

public class Demo2 {
    public static void main(String[] args) {
        // TreeSet

        TreeSet<Integer> set = new TreeSet<>();
        // Set<Integer> set = new TreeSet<>(List.of(2,5,7,9));

        set.add(80);
        set.add(23);
        set.add(10);
        set.add(90);
        set.add(50);

        // SortedSet Interface --> O(log N)
        // System.out.println(set.first());
        // System.out.println(set.last());

        // fromElement: inclusive, toElement: exclusive

        // System.out.println(set.headSet(80 /*exclusive */));
        // System.out.println(set.tailSet(80/*inclusive */));

        // System.out.println(set.subSet(23, 80));

        // NavigableSet

        // largest number smaller than 80
        // System.out.println(set.lower(80));

        // greatest element less than or equal to 80
        // System.out.println(set.floor(80));

        // System.out.println(set.higher(80)); // smallest number greater than 80
        // System.out.println(set.ceiling(80)); // smallest number greater than 80 or equal to 80

        // System.out.println(set.pollFirst());
        // System.out.println(set.pollLast());

        // System.out.println(set.first());
        // System.out.println(set.last());

        // System.out.println(set.descendingSet());
        // Iterator<Integer> it = set.descendingIterator();

        // while(it.hasNext()){
        //     System.out.println(it.next());
        // }

        System.out.println(set.headSet(80, true));
        System.out.println(set.tailSet(80, false));
        System.out.println(set.subSet(10, true, 80, true));
    }
}


// BST --> leftest most node --> smallest, rightest most node --> largest