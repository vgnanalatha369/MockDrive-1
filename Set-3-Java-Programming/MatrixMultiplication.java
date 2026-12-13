import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns of first matrix: ");
        int rowsA = sc.nextInt();
        int colsA = sc.nextInt();

        int[][] a = new int[rowsA][colsA];

        System.out.println("Enter first matrix elements:");
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsA; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter rows and columns of second matrix: ");
        int rowsB = sc.nextInt();
        int colsB = sc.nextInt();

        int[][] b = new int[rowsB][colsB];

        System.out.println("Enter second matrix elements:");
        for (int i = 0; i < rowsB; i++) {
            for (int j = 0; j < colsB; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        if (colsA != rowsB) {
            System.out.println("Matrix multiplication is not possible");
        } else {
            int[][] result = new int[rowsA][colsB];

            for (int i = 0; i < rowsA; i++) {
                for (int j = 0; j < colsB; j++) {
                    for (int k = 0; k < colsA; k++) {
                        result[i][j] += a[i][k] * b[k][j];
                    }
                }
            }

            System.out.println("Result matrix:");
            for (int i = 0; i < rowsA; i++) {
                for (int j = 0; j < colsB; j++) {
                    System.out.print(result[i][j] + " ");
                }
                System.out.println();
            }
        }

        sc.close();
    }
}
