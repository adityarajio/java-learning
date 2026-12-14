import java.util.*;

public class Demo5 {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(101, "Aditya");
        map.put(102, "Rohit");
        map.put(103, "Rohan");

        // System.out.println(map.firstKey());
        // System.out.println(map.lastKey());

        // SortedMap

        // System.out.println(map.headMap(103));
        // System.out.println(map.tailMap(103));
        // System.out.println(map.subMap(101, 102));

        // NavigableMap Interface
        // System.out.println(map.lowerKey(102));
        // System.out.println(map.lowerEntry(102));

        // System.out.println(map.higherKey(102));
        // System.out.println(map.higherEntry(102));

        // System.out.println(map.descendingMap());

        System.out.println(map.subMap(101, true, 103, true));
    }
}
