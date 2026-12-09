package Binary_Search;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int target;
        System.out.print("Enter element to be found: ");
        target = sc.nextInt();
        int index = binarySearch(arr, target);

        if (index == -1) {
            System.out.println(target+" is not found");
        } else {
            System.out.println(target+" is found at: "+index);
        }
    }

    public static int binarySearch(int[] arr, int target){
        int n = arr.length;
        int lo = 0, hi = n - 1;
        while (lo <= hi){
            int mid = (lo + hi) / 2;
            if (arr[mid] == target) return mid;
            else if (arr[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }
}
