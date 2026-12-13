package Set6;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LongestSubarrayWithEqualZerosAndOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Map<Integer, Integer> map = new HashMap<>();

        map.put(0, -1);

        int sum = 0;
        int maxLength = 0;

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();

            if (value == 0) {
                sum--;
            } else {
                sum++;
            }

            if (map.containsKey(sum)) {
                int length = i - map.get(sum);
                maxLength = Math.max(maxLength, length);
            } else {
                map.put(sum, i);
            }
        }

        System.out.println(maxLength);

        sc.close();
    }
}