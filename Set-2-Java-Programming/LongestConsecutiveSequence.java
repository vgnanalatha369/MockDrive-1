import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        Set<Integer> set = new HashSet<>();

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            set.add(arr[i]);
        }

        int longest = 0;

        for (int number : set) {
            if (number == Integer.MIN_VALUE || !set.contains(number - 1)) {
                int current = number;
                int length = 1;

                while (current != Integer.MAX_VALUE && set.contains(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        System.out.println("Longest consecutive sequence length: " + longest);
        sc.close();
    }
}
