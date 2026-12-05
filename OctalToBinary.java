import java.util.Scanner;

class OctalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter octal number: ");
        String n = sc.next();

        int decimal = Integer.parseInt(n, 8);

        String binary =
            Integer.toBinaryString(decimal);

        System.out.println("Binary = " + binary);

        sc.close();
    }
}