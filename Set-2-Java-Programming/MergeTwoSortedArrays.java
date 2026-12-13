import java.util.Scanner;
import java.util.Arrays;

public class MergeTwoSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n = sc.nextInt();
        int[] first = new int[n];

        System.out.println("Enter first sorted array:");
        for (int i = 0; i < n; i++) {
            first[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int m = sc.nextInt();
        int[] second = new int[m];

        System.out.println("Enter second sorted array:");
        for (int i = 0; i < m; i++) {
            second[i] = sc.nextInt();
        }

        int[] merged = new int[n + m];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < n && j < m) {
            if (first[i] <= second[j]) {
                merged[k++] = first[i++];
            } else {
                merged[k++] = second[j++];
            }
        }

        while (i < n) {
            merged[k++] = first[i++];
        }

        while (j < m) {
            merged[k++] = second[j++];
        }

        System.out.println("Merged array: " + Arrays.toString(merged));
        sc.close();
    }
}
