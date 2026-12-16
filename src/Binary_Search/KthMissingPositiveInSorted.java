package Binary_Search;

import java.util.Scanner;

public class KthMissingPositiveInSorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k;
        System.out.print("Enter Kth number to search: ");
        k = sc.nextInt();
        int number = KthMissingNumber(arr, k);

        System.out.println(k+"th missing number is: "+number);
    }

    public static int KthMissingNumber(int[] arr, int k){
        int lo = 0, hi = arr.length - 1;
        while (lo <= hi){
            int mid = (lo + hi) / 2;
            int correctNo = mid + 1;
            int missing = arr[mid] - correctNo;
            if (missing >= k) hi = mid - 1;
            else lo = mid + 1;
        }
        return hi + 1 + k;
    }
}
