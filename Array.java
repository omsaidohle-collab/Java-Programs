import java.util.Arrays;
import java.util.Scanner;

class ArraySort {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid array size");
            sc.close();
            return;
        }

        int a[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        Arrays.sort(a);

        System.out.println("Sorted Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }

        int mid = n / 2;

        System.out.println("\nMiddle Index = " + mid);
        System.out.println("Middle Value = " + a[mid]);

        sc.close();
    }
}