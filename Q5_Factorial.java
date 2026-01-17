import java.util.*;
class Q5_Factorial {
    static long iterative(int n) {//iterative way
        long f = 1;
        for (int i = 1; i <= n; i++) f *= i;
        return f;
    }
    static long recursive(int n) { //recursive way
        if (n <= 1) return 1;
        return n * recursive(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(iterative(n) + " " + recursive(n));
        sc.close();
    }
}