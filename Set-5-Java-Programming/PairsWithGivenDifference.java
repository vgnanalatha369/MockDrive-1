import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class PairsWithGivenDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        Set<Integer> values = new HashSet<>();

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            values.add(arr[i]);
        }

        System.out.print("Enter difference: ");
        long difference = Math.abs((long) sc.nextInt());

        Set<String> printedPairs = new HashSet<>();
        boolean found = false;

        System.out.println("Pairs with given difference:");
        for (int value : arr) {
            long other = (long) value + difference;

            if (other >= Integer.MIN_VALUE && other <= Integer.MAX_VALUE
                    && values.contains((int) other)) {
                String key = value + "," + other;

                if (printedPairs.add(key)) {
                    System.out.println("(" + value + ", " + other + ")");
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No pairs found");
        }

        sc.close();
    }
}
