package Binary_Search;

import java.util.Scanner;

public class BinarySearchWithFirstOccurrence {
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
        int index = binarySearchWithFirstOccurrence(arr, target);

        if (index == -1) {
            System.out.println(target+" is not found");
        } else {
            System.out.println(target+" is found at: "+index);
        }

    }

    public static int binarySearchWithFirstOccurrence(int[] arr, int tar){
        int lo = 0, hi = arr.length - 1, idx = -1;
        while (lo <= hi){
            int mid = (lo + hi) / 2;
            if (arr[mid] < tar)
                lo = mid + 1;
            else if (arr[mid] > tar)
                hi = mid - 1;
            else { //arr[mid] == tar
                idx = mid;
                hi = mid - 1;
            }
        }
        return idx;
    }
}
