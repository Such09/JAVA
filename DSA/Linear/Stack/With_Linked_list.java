package DSA.Linear.Stack;

class Node {
    int data;
    Node next;

    Node(int value) {
        this.data = value;
        this.next = null;
    }
}

class Stack {
    Node head;
    Stack(){
        this.head = null;
    }

    // push element in stack
    void push(int value){
        Node newNode = new Node(value);
        if(head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    // pop element in stack
    void pop() {
        if(head == null) {
            IO.println("stack is empty.");
            return;
        }
        
        head = head.next;
    }

    // top element in stack
    void top() {
        if(head == null) {
            IO.println("stack is empty.");
            return;
        }

        IO.println(head.data);
    }

    // cheack stack is empty or not
    boolean empty(){
        if(head == null) {
            return true;
        }

        return false;
    }
}

public class With_Linked_list {
    public static void main(String[] args) {
        Stack sta = new Stack();

        sta.push(10);
        sta.push(20);
        sta.push(30);
        sta.push(40);

        while (!sta.empty()) {  // check stack is empty or not
            sta.top();          // access top element in stack
            sta.pop();          // delete top element in stack
        }

        sta.pop();
    }
}