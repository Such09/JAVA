package DSA.Linear.Queue;

import java.util.ArrayList;

public class With_array {
    ArrayList<Integer> queue = new ArrayList<>();

    // Insert element in queue
    void push(int element) {
        queue.add(element);
    }

    // Delete front element in queue
    void pop() {
        queue.removeFirst();
    }

    // Access front element
    void front() {
        if (queue.isEmpty()) {
            IO.println("queue is empty.");
            return;
        }

        IO.println(queue.get(0));
    }

    // Cheack array is empty or not
    boolean isEmpty() {
        if (queue.isEmpty()) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        With_array q = new With_array();
        q.push(10);
        q.push(20);
        q.push(30);
        q.push(40);
        q.push(50);

        while (!q.isEmpty()) {
            q.front();

            q.pop();
        }

        q.front();
    }
}
