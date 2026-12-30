package DSA.Linear.Queue;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Queue {
    Node head;

    Queue() {
        this.head = null;
    }

    // push element in queue
    void push(int value) {
        Node newNode = new Node(value);

        if(head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // delete front element
    void pop() {
        if(head == null) {
            IO.println("Queue is empty.");
            return ;
        }

        head = head.next;
    }

    // access front element
    void front() {
        if(head == null) {
            IO.println("Queue is empty.");
            return ;
        }

        IO.println(head.data);
    }

    // chack queue is empty or not
    boolean isEmpty() {
        if(head == null)
            return true;

        return false;
    }
}

public class With_Linked_list {
    public static void main(String[] args) {
        Queue q = new Queue();

        q.push(10);
        q.push(20);
        q.push(30);
        q.push(40);
        q.push(50);

        while (!q.isEmpty()) {
            q.front();
            q.pop();
        }

        q.pop();
    }
}
