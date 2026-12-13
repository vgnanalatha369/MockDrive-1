package Set6;

import java.util.Scanner;

public class MaximumProductSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        long maxProduct = arr[0];
        long minProduct = arr[0];
        long answer = arr[0];

        for (int i = 1; i < n; i++) {

            int value = arr[i];

            if (value < 0) {
                long temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            maxProduct = Math.max(value, maxProduct * value);
            minProduct = Math.min(value, minProduct * value);

            answer = Math.max(answer, maxProduct);
        }

        System.out.println(answer);

        sc.close();
    }
}