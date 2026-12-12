package Binary_Search;

import java.util.Scanner;

public class MaxNegAndPosInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(maximumCount(arr));
    }

    public static int maximumCount(int[] nums){
        int n = nums.length;

        int lo = 0, hi = n - 1;
        int firstNonNegative = n;

        // For finding first non-negative number
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] >= 0) {
                firstNonNegative = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        lo = 0;
        hi = n - 1;
        int firstPositive = n;

        // For finding first positive number
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] > 0) {
                firstPositive = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        int neg = firstNonNegative;
        int pos = n - firstPositive;

        return Math.max(neg, pos);
    }
}
