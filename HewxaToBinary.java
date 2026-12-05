import java.util.Scanner;

class HexToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hexadecimal number: ");
        String n = sc.next();

        int decimal = Integer.parseInt(n, 16);

        String binary =
            Integer.toBinaryString(decimal);

        System.out.println("Binary = " + binary);

        sc.close();
    }
}