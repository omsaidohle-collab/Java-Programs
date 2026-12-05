import java.util.Scanner;

class BinaryToOctal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String n = sc.next();

        int decimal = Integer.parseInt(n, 2);

        String octal =
            Integer.toOctalString(decimal);

        System.out.println("Octal = " + octal);

        sc.close();
    }
}