import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int sum = n * (n + 1) / 2;

        System.out.println("Enter " + (n - 1) + " array elements:");
        for (int i = 0; i < n - 1; i++) {
            sum = sum - sc.nextInt();
        }

        System.out.println("Missing number: " + sum);
        sc.close();
    }
}
