package Set6;

import java.util.Scanner;

public class MedianOfTwoSortedArrays {

    static double findMedian(int[] a, int[] b) {

        if (a.length > b.length) {
            return findMedian(b, a);
        }

        int m = a.length;
        int n = b.length;

        int low = 0;
        int high = m;

        while (low <= high) {

            int cut1 = (low + high) / 2;
            int cut2 = (m + n + 1) / 2 - cut1;

            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : a[cut1 - 1];
            int right1 = (cut1 == m) ? Integer.MAX_VALUE : a[cut1];

            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : b[cut2 - 1];
            int right2 = (cut2 == n) ? Integer.MAX_VALUE : b[cut2];

            if (left1 <= right2 && left2 <= right1) {

                if ((m + n) % 2 == 0) {
                    int leftMax = Math.max(left1, left2);
                    int rightMin = Math.min(right1, right2);

                    return ((double) leftMax + rightMin) / 2;
                }

                return Math.max(left1, left2);
            }

            else if (left1 > right2) {
                high = cut1 - 1;
            }

            else {
                low = cut1 + 1;
            }
        }

        return 0.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int[] a = new int[m];

        for (int i = 0; i < m; i++) {
            a[i] = sc.nextInt();
        }

        int n = sc.nextInt();
        int[] b = new int[n];

        for (int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
        }

        System.out.println(findMedian(a, b));

        sc.close();
    }
}