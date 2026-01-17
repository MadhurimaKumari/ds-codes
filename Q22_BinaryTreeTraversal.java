import java.util.*;
class Q22_BinaryTreeTraversal {
    static class Node {
        int data;
        Node left, right;
        Node(int d) { data = d; }
    }
    static Scanner sc = new Scanner(System.in);
    static Node build() {
        int x = sc.nextInt();
        if (x == -1) return null;
        Node n = new Node(x);
        n.left = build();
        n.right = build();
        return n;
    }
    static void inorder(Node r) {
        if (r == null) return;
        inorder(r.left);
        System.out.print(r.data + " ");
        inorder(r.right);
    }
    public static void main(String[] args) {
        Node root = build();
        inorder(root);
    }
}