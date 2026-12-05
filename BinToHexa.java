import java.util.Scanner;

class BinaryToHex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String n = sc.next();

        int decimal = Integer.parseInt(n, 2);

        String hex =
            Integer.toHexString(decimal);

        System.out.println("Hexadecimal = " +
            hex.toUpperCase());

        sc.close();
    }
}