class RandomNumbers {
    public static void main(String[] args) {

        System.out.println("Eight Random Numbers:");

        for (int i = 1; i <= 8; i++) {

            int n = (int)(Math.random() * 251) - 200;

            System.out.print(n + " ");
        }
    }
}