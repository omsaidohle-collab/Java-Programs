import java.util.Scanner;

class SquareRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        double n = sc.nextDouble();

        if (n < 0) {
            System.out.println("Invalid number");
        } else {
            double x = n;

            if (n > 0) {
                for (int i = 0; i < 100; i++) {
                    x = 0.5 * (x + n / x);
                }
            }

            System.out.println("Square root = " + x);
        }

        sc.close();
    }
}