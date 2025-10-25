import java.util.Scanner;

public class Q1 {
    static int[] arr = new int[100];
    static int n = 0;

    static void create(Scanner sc) {
        System.out.print("Enter number of elements: ");
        n = sc.nextInt();
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
    }

    static void display() {
        if (n == 0) System.out.println("Array is empty");
        else {
            System.out.print("Array elements: ");
            for (int i = 0; i < n; i++) System.out.print(arr[i] + " ");
            System.out.println();
        }
    }

    static void insert(Scanner sc) {
        System.out.print("Enter position to insert (0 to " + n + "): ");
        int pos = sc.nextInt();
        System.out.print("Enter value: ");
        int val = sc.nextInt();
        for (int i = n; i > pos; i--) arr[i] = arr[i - 1];
        arr[pos] = val;
        n++;
    }

    static void delete(Scanner sc) {
        System.out.print("Enter position to delete (0 to " + (n-1) + "): ");
        int pos = sc.nextInt();
        for (int i = pos; i < n-1; i++) arr[i] = arr[i + 1];
        n--;
    }

    static void linearSearch(Scanner sc) {
        System.out.print("Enter element to search: ");
        int x = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if (arr[i] == x) {
                System.out.println("Element found at position " + i);
                return;
            }
        }
        System.out.println("Element not found");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n---MENU---\n1.CREATE\n2.DISPLAY\n3.INSERT\n4.DELETE\n5.LINEAR SEARCH\n6.EXIT");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch(choice) {
                case 1: create(sc); break;
                case 2: display(); break;
                case 3: insert(sc); break;
                case 4: delete(sc); break;
                case 5: linearSearch(sc); break;
                case 6: System.out.println("Exiting"); break;
                default: System.out.println("Invalid choice");
            }
        } while(choice != 6);
        sc.close();
    }
}
