package DSA.Linear.Stack;

import java.util.ArrayList;

public class With_array {
    ArrayList<Integer> sta = new ArrayList<>();

    // push element in front
    void push(int value) {
        sta.addFirst(value);
    }

    // pop element in front
    void pop() {
        if(sta.isEmpty()){
            IO.println("stack is empty.");
            return;
        }

        sta.removeFirst();
    }

    // access first element - 0 index
    void top() {
       if(sta.isEmpty()){
            IO.println("stack is empty.");
            return;
        } 

        IO.println(sta.get(0));
    }

    // cheack stack is empty or not
    boolean isEmpty() {
        if(sta.isEmpty())
            return true;
        
        return false;
    }

    public static void main(String[] args) {
        With_array stack = new With_array();

        stack.push(10);         // push element in stack
        stack.push(20);
        stack.push(30);

        while (!stack.isEmpty()) {      // cheack stack is empty or not
            stack.top();            // access top element in stack
            stack.pop();            // delete top element in stack
        }

        stack.pop();
    }
}
