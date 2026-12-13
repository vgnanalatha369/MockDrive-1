import java.util.Scanner;
import java.util.PriorityQueue;
import java.util.HashSet;
import java.util.Set;

public class KthLargestDistinctElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        if (k <= 0) {
            System.out.println("Invalid K");
            sc.close();
            return;
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        Set<Integer> seen = new HashSet<>();

        for (int value : arr) {
            if (seen.add(value)) {
                minHeap.offer(value);

                if (minHeap.size() > k) {
                    minHeap.poll();
                }
            }
        }

        if (seen.size() < k) {
            System.out.println("Kth largest distinct element does not exist");
        } else {
            System.out.println("Kth largest distinct element: " + minHeap.peek());
        }

        sc.close();
    }
}
