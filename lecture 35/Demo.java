import java.util.*;

public class Demo {
    public static void main(String[] args) {
        Queue<Integer> queue = new ArrayDeque<>();
        // single ended queue

        // enque
        queue.add(1); // throws exception when failed (unsafe)
        queue.offer(2); // return false when failed (safer)
        queue.offer(3);

        // front access method
        System.out.println(queue.peek()); // returns null when founds no element (safer)
        System.out.println(queue.element()); // can throw exception when founds no element (unsafe)

        // element remove
        queue.remove(); // return exception when it can't remove (unsafe)
        queue.poll(); // (safer) returns null when it can't remove
    }
}
