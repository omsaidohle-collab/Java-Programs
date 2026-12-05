import java.util.Scanner;

class HarmonicSeries {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        double sum = 0;

        for (int i = 1; i <= n; i++) {

            System.out.print("1/" + i + " ");

            sum = sum + (1.0 / i);
        }

        System.out.println("\nSum = " + sum);

        sc.close();
    }
}