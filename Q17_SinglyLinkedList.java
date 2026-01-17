import java.util.*;
class Q17_SinglyLinkedList {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null, tail = null;
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            Node t = new Node(sc.nextInt());
            if (head == null) head = tail = t;
            else { tail.next = t; tail = t; }
        }
         Node p = head;
        while (p != null) {
            System.out.print(p.data);
            if (p.next != null) {
                System.out.print("->");
            }
            p = p.next;
        }

        sc.close();
    }
}