package org.example;


public class MiddelElementOfLinkedList {
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        Node headeven = new Node(1);
        headeven.next = new Node(2);
        headeven.next.next = new Node(3);
        headeven.next.next.next = new Node(4);
        headeven.next.next.next.next = new Node(5);
        headeven.next.next.next.next.next = new Node(6);

        System.out.println("Odd list " + findMiddleElement(head).data);

        System.out.println("even list " + findMiddleElement(headeven).data);
    }

    public static Node findMiddleElement(Node head) {
        if (head == null) {
            return head;
        }
        Node slower = head;
        Node faster = head;

        while (faster != null && faster.next != null) {
            faster = faster.next.next;
            slower = slower.next;
        }

        return slower;
    }

}


class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

