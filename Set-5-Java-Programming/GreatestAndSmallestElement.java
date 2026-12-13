import java.util.Scanner;

public class GreatestAndSmallestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array must contain at least one element");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int smallest = arr[0];
        int greatest = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }

            if (arr[i] > greatest) {
                greatest = arr[i];
            }
        }

        System.out.println("Smallest = " + smallest);
        System.out.println("Greatest = " + greatest);
        sc.close();
    }
}
