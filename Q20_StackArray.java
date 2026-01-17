import java.util.*;
class Q20_StackArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] stack = new int[n];
        int top = -1;
        for (int i = 0; i < n; i++) stack[++top] = sc.nextInt();
        while (top >= 0) System.out.print(stack[top--] + " ");
    }
}