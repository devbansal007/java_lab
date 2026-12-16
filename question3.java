
import java.util.*;

public class Main {

    class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    Node head = null;
    Node tail = null;

    void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    void insert(int X, int P) {
        Node temp = head;

        for (int i = 0; i < P; i++) {
            temp = temp.next;
        }

        Node newNode = new Node(X);

        newNode.next = temp.next;
        newNode.prev = temp;

        if (temp.next != null) {
            temp.next.prev = newNode;
        } else {
            tail = newNode;
        }

        temp.next = newNode;
    }

    void print() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Main ll = new Main();

        ll.add(10);
        ll.add(20);
        ll.add(30);
        ll.add(40);

        ll.insert(25, 1);

        ll.print();
    }
}
