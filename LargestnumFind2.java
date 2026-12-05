import java.util.Scanner;

class LargestNumber {
    public static void main(String[] args) {
        Scanner sc = new
Scanner(System.in);

System.out.println("Enter three numbers:");
int a = sc.nextInt();
int b = sc.nextInt();
int c = sc.nextInt();

int max = Math.max(a, Math.max(b, c));
System.out.println("The largest number is: " + max);
sc.close();
    }
}