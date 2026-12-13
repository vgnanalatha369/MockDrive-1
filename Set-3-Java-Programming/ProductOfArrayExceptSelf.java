import java.util.Scanner;
import java.util.Arrays;

public class ProductOfArrayExceptSelf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] result = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int prefix = 1;

        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix = prefix * arr[i];
        }

        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * suffix;
            suffix = suffix * arr[i];
        }

        System.out.println("Product array: " + Arrays.toString(result));
        sc.close();
    }
}
