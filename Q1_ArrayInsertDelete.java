import java.util.Scanner;

class Q1_ArrayInsertDelete {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[100];
        int n = sc.nextInt();
        for (int i = 0; i <= n; i++) {
            arr[i] = sc.nextInt();
        }

        //INSERT
        int insertPos = sc.nextInt();  
        int insertVal = sc.nextInt();   

        if (insertPos >= 1 && insertPos <= n + 1) {
            for (int i = n - 1; i >= insertPos - 1; i--) {
                arr[i + 1] = arr[i];
            }
            arr[insertPos - 1] = insertVal;
            n++;
        } else {
            System.out.println("Invalid insertion position");
        }

        //DELETE
        int deletePos = sc.nextInt();  

        if (deletePos >= 1 && deletePos <= n) {
            for (int i = deletePos - 1; i < n - 1; i++) {
                arr[i] = arr[i + 1];
            }
            n--;
        } else {
            System.out.println("Invalid deletion position");
        }

        //Print
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
