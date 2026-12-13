import java.util.Scanner;

public class GCDAndLCM {
    public static int findGCD(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }

        return a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int first = sc.nextInt();

        System.out.print("Enter second number: ");
        int second = sc.nextInt();

        int gcd = findGCD(first, second);
        long lcm;

        if (first == 0 || second == 0) {
            lcm = 0;
        } else {
            lcm = Math.abs((long) first / gcd * second);
        }

        System.out.println("GCD: " + gcd);
        System.out.println("LCM: " + lcm);

        sc.close();
    }
}
