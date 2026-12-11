package Binary_Search;

import java.util.Scanner;

public class FloorInASortedArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter element to find floor of: ");
        int x = sc.nextInt();

        int index = findFloor(arr, x);
        if (index == -1)
            System.out.println("Floor of "+x+" is not found");
        else
            System.out.print("Floor of "+x+" is at index: "+index);
    }

    public static int findFloor(int[] arr, int x){
        int lo = 0, hi = arr.length - 1, idx = -1;
        while (lo <= hi){
            int mid = (lo + hi) / 2;
            if (arr[mid] > x)
                hi = mid - 1;
            else {
                idx = mid;
                lo = mid + 1;
            }
        }
        return idx;
    }
}