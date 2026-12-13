import java.util.Scanner;
public class LongestIncreasingSubsequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n], tails = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        int length = 0;
        for (int number : arr) {
            int left = 0, right = length;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] < number) left = mid + 1;
                else right = mid;
            }
            tails[left] = number;
            if (left == length) length++;
        }
        System.out.println("Longest increasing subsequence length: " + length);
        sc.close();
    }
}
