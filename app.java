import java.util.Scanner;

public class app {

    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= num/2; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static int sumNatural(int n) {
        return n * (n + 1) / 2;
    }

    public static String toBinary(int n) {
        return Integer.toBinaryString(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        System.out.println("Prime: " + isPrime(num));
        System.out.println("Sum of natural numbers: " + sumNatural(num));
        System.out.println("Binary value: " + toBinary(num));
    }
}
