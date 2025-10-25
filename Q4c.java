import java.util.Scanner;

public class Q4c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and columns of matrix: ");
        int r = sc.nextInt();
        int c = sc.nextInt();
        int[][] mat = new int[r][c];
        System.out.println("Enter elements of matrix:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                mat[i][j] = sc.nextInt();

        int[][] transpose = new int[c][r];
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                transpose[j][i] = mat[i][j];

        System.out.println("Transpose of the matrix:");
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) System.out.print(transpose[i][j] + " ");
            System.out.println();
        }
        sc.close();
    }
}

