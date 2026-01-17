import java.util.*;
class Q7_TowerOfHanoi {
    static void solve(int n, char from, char to, char aux) {
        if (n == 1) {
            System.out.print(from + "->" + to + " ");
            return;
        }
        solve(n - 1, from, aux, to);
        System.out.print(from + "->" + to + " ");
        System.out.println();
        solve(n - 1, aux, to, from);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        solve(n, 'A', 'C', 'B');
    }
}