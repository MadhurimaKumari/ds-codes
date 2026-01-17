import java.util.*;
class Q25_DFS {
    static int[][] g;
    static boolean[] vis;
    static void dfs(int x) {
        vis[x] = true;
        System.out.print(x + " ");
        for (int i = 0; i < g.length; i++)
            if (g[x][i] == 1 && !vis[i]) dfs(i);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), e = sc.nextInt();
        g = new int[n][n];
        vis = new boolean[n];
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            g[u][v] = g[v][u] = 1;
        }
        dfs(0);
    }
}