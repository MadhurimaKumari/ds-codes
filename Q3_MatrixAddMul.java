import java.util.*;
class Q3_MatrixAddMul {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r1 = sc.nextInt(), c1 = sc.nextInt();
        int r2 = sc.nextInt(), c2 = sc.nextInt();

        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];

        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c1; j++)
                A[i][j] = sc.nextInt();

        for (int i = 0; i < r2; i++)
            for (int j = 0; j < c2; j++)
                B[i][j] = sc.nextInt();

        if (r1 == r2 && c1 == c2) {
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c1; j++)
                    System.out.print(A[i][j] + B[i][j] + " ");
                System.out.println();
            }
        }

        if (c1 == r2) {
            int[][] M = new int[r1][c2];
            for (int i = 0; i < r1; i++)
                for (int j = 0; j < c2; j++)
                    for (int k = 0; k < c1; k++)
                        M[i][j] += A[i][k] * B[k][j];

            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++)
                    System.out.print(M[i][j] + " ");
                System.out.println();
            }
        }
        sc.close();
    }
}