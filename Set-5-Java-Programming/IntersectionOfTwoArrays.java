import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class IntersectionOfTwoArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first array size: ");
        int n = sc.nextInt();

        Set<Integer> firstSet = new HashSet<>();

        System.out.println("Enter first array elements:");
        for (int i = 0; i < n; i++) {
            firstSet.add(sc.nextInt());
        }

        System.out.print("Enter second array size: ");
        int m = sc.nextInt();

        Set<Integer> intersection = new HashSet<>();

        System.out.println("Enter second array elements:");
        for (int i = 0; i < m; i++) {
            int value = sc.nextInt();

            if (firstSet.contains(value)) {
                intersection.add(value);
            }
        }

        System.out.println("Common distinct elements: " + intersection);
        sc.close();
    }
}
