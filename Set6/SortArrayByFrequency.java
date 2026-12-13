package Set6;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class SortArrayByFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        Integer[] result = new Integer[n];

        for (int i = 0; i < n; i++) {
            result[i] = arr[i];
        }

        Arrays.sort(result, (a, b) -> {
            if (!map.get(a).equals(map.get(b))) {
                return map.get(a) - map.get(b);
            }

            return a - b;
        });

        System.out.println(Arrays.toString(result));

        sc.close();
    }
}