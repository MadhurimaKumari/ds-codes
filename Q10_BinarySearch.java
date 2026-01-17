import java.util.*;
class Q10_BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int key = sc.nextInt();
        int l = 0, h = n - 1;
        while (l <= h) {
            int m = (l + h) / 2;
            if (arr[m] == key) {
                System.out.print(m);
                return;
            } else if (key < arr[m]) {
                h = m - 1;
            } else {
                l = m + 1;
            }
        }
        System.out.print(-1);
    }
}