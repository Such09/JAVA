package DSA.Linear;

// Node class - define Node structure
class Node {
    int data;
    Node next;

    Node(int value) {
        this.data = value;
        this.next = null;
    }
}

class LL {
    Node head;
    LL() {
        this.head = null;
    }

    // Push node in link list on fornt side
    void push_front(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    // Push node in back side
    void push_back(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }


    // Dispay Link list
    void Display() {
        Node temp = head;

        while (temp.next != null) {
            IO.print(temp.data + " -> ");
            temp = temp.next;
        }
        IO.print(temp.data);
    }
}

public class LinkList {

    public static void main(String[] args) {
        LL list = new LL();

        list.push_front(10);
        list.push_front(20);
        list.push_front(30);
        list.push_front(40);
        
        list.push_back(50);
        list.push_back(90);

        list.Display();
    }
}
