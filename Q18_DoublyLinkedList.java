import java.util.Scanner;

class Q18_DoublyLinkedList {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int d) {
            data = d;
            prev = next = null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node head = null, tail = null;

        int n = sc.nextInt(); 

        for (int i = 0; i < n; i++) {
            Node t = new Node(sc.nextInt());

            if (head == null) {
                head = tail = t;
            } else {
                tail.next = t;
                t.prev = tail;
                tail = t;
            }
        }
        Node p = head;
        while (p != null) {
            System.out.print(p.data);
            if (p.next != null) {
                System.out.print("<->");
            }
            p = p.next;
        }

        sc.close();
    }
}
