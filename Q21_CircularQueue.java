import java.util.*;
class Q21_CircularQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) q.add(sc.nextInt());
        while (!q.isEmpty()) System.out.print(q.poll() + " ");
        sc.close();
    }
}