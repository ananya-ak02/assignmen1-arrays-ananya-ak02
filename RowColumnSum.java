import java.util.Scanner;

public class RowColumnSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[r][c];

        System.out.println("Enter elements of the matrix:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                mat[i][j] = sc.nextInt();

        // Sum of rows
        for (int i = 0; i < r; i++) {
            int sumRow = 0;
            for (int j = 0; j < c; j++)
                sumRow += mat[i][j];
            System.out.println("Sum of row " + (i + 1) + ": " + sumRow);
        }

        // Sum of columns
        for (int j = 0; j < c; j++) {
            int sumCol = 0;
            for (int i = 0; i < r; i++)
                sumCol += mat[i][j];
            System.out.println("Sum of column " + (j + 1) + ": " + sumCol);
        }

        sc.close();
    }
}
