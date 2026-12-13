package Set7;

import java.util.Scanner;
import java.util.Arrays;

public class RearrangeAlternatingPositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] positive = new int[n];
        int[] negative = new int[n];

        int p = 0;
        int ne = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                positive[p++] = arr[i];
            } else if (arr[i] < 0) {
                negative[ne++] = arr[i];
            }
        }

        int[] result = new int[n];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < p && j < ne) {
            result[k++] = positive[i++];
            result[k++] = negative[j++];
        }

        while (i < p) {
            result[k++] = positive[i++];
        }

        while (j < ne) {
            result[k++] = negative[j++];
        }

        while (k < n) {
            result[k++] = 0;
        }

        System.out.println(Arrays.toString(result));

        sc.close();
    }
}