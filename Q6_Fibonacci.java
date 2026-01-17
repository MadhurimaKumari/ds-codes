import java.util.*;
class Q6_Fibonacci {
    static int fib(int n) { //recursive
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        return fib(n - 1) + fib(n - 2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

         for (int i = 0; i < n; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
        int a = 0, b = 1;
        System.out.print(a + " ");
        if (n > 0) System.out.print(b + " ");

        for (int i = 2; i < n; i++) { //iterative
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
        
    }
}


       
