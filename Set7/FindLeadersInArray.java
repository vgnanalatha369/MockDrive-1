package Set7;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class FindLeadersInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        ArrayList<Integer> leaders = new ArrayList<>();

        int max = arr[n - 1];

        leaders.add(max);

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] >= max) {
                max = arr[i];
                leaders.add(arr[i]);
            }
        }

        Collections.reverse(leaders);

        System.out.println(leaders);

        sc.close();
    }
}