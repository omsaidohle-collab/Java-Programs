import java.util.Scanner;

class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        System.out.println("Binary = " +
            Integer.toBinaryString(n));

        sc.close();
    }
}