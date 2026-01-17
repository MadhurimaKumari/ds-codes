import java.util.*;
class Q11_FirstLastOccurrence {
    static int first(int[] a, int x) {
        int l = 0, h = a.length - 1, ans = -1;
        while (l <= h) {
            int m = (l + h) / 2;
            if (a[m] == x) { ans = m; h = m - 1; }
            else if (x < a[m]) h = m - 1;
            else l = m + 1;
        }
        return ans;
    }
    static int last(int[] a, int x) {
        int l = 0, h = a.length - 1, ans = -1;
        while (l <= h) {
            int m = (l + h) / 2;
            if (a[m] == x) { ans = m; l = m + 1; }
            else if (x < a[m]) h = m - 1;
            else l = m + 1;
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int x = sc.nextInt();
        System.out.print(first(a, x) + " " + last(a, x));
    }
}