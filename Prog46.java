import java.util.Scanner;

public class Prog46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size of first matrix
        System.out.print("Enter number of rows in first matrix: ");
        int r1 = sc.nextInt();
        System.out.print("Enter number of columns in first matrix: ");
        int c1 = sc.nextInt();

        // Input size of second matrix
        System.out.print("Enter number of rows in second matrix: ");
        int r2 = sc.nextInt();
        System.out.print("Enter number of columns in second matrix: ");
        int c2 = sc.nextInt();

        // Check if multiplication is possible
        if (c1 != r2) {
            System.out.println("Matrix multiplication not possible! (c1 != r2)");
            return;
        }

        int[][] a = new int[r1][c1];
        int[][] b = new int[r2][c2];
        int[][] product = new int[r1][c2];

        // Input first matrix
        System.out.println("Enter first matrix:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Input second matrix
        System.out.println("Enter second matrix:");
        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        // Matrix multiplication
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                product[i][j] = 0;
                for (int k = 0; k < c1; k++) {  // or k < r2
                    product[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        // Print result
        System.out.println("Resultant Matrix (Multiplication):");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(product[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
