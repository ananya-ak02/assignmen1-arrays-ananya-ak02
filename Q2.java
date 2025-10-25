import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        int[] temp = new int[n];
        int newSize = 0;

        for (int i = 0; i < n; i++) {
            boolean exists = false;
            for (int j = 0; j < newSize; j++) {
                if (arr[i] == temp[j]) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                temp[newSize++] = arr[i];
            }
        }

        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < newSize; i++) System.out.print(temp[i] + " ");
        sc.close();
    }
}

