import java.util.Scanner;

class Q19_CircularLinkedList {

    static class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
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
                tail.next = head;   
            } else {
                tail.next = t;
                tail = t;
                tail.next = head;   
            }
        }
        if (head != null) {
            Node p = head;
            do {
                System.out.print(p.data + "->");
                p = p.next;
            } while (p != head);

            System.out.print("(back to head)");
        }

        sc.close();
    }
}
