import java.util.*;
class Q24_BFS{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), e = sc.nextInt();
        int[][] g = new int[n][n];
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            g[u][v] = g[v][u] = 1;
        }
        boolean[] vis = new boolean[n];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        vis[0] = true;
        while (!q.isEmpty()) {
            int x = q.poll();
            System.out.print(x + " ");
            for (int i = 0; i < n; i++)
                if (g[x][i] == 1 && !vis[i]) {
                    vis[i] = true;
                    q.add(i);
                }
        }
        sc.close();
    }
}