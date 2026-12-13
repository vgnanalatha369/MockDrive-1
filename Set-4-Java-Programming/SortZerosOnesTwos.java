import java.util.Scanner;
import java.util.Arrays;
public class SortZerosOnesTwos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter only 0s, 1s and 2s:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int low = 0, mid = 0, high = n - 1;
        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low]; arr[low] = arr[mid]; arr[mid] = temp;
                low++; mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else if (arr[mid] == 2) {
                int temp = arr[mid]; arr[mid] = arr[high]; arr[high] = temp;
                high--;
            } else {
                System.out.println("Invalid value: array must contain only 0, 1 and 2");
                sc.close(); return;
            }
        }
        System.out.println("Sorted array: " + Arrays.toString(arr));
        sc.close();
    }
}
