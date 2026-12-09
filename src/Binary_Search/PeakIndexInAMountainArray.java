package Binary_Search;

import java.util.Scanner;

public class PeakIndexInAMountainArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter elements of array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int peak = peakIndexInMountainArray(arr);
        if (peak == 0)
            System.out.println("Peak of array: "+(peak + 1)+"st index");
        else if (peak == 1)
            System.out.println("Peak of array: "+(peak + 1)+"nd index");
        else if (peak == 2)
            System.out.println("Peak of array: "+(peak + 1)+"rd index");
        else
            System.out.println("Peak of array: "+(peak + 1)+"th index");
        System.out.println("Peak element: "+arr[peak]);

    }

    public static int peakIndexInMountainArray(int[] arr) {
        int lo = 1, hi = arr.length - 2;
        while (lo <= hi){
            int mid = (lo + hi) / 2;
            if (arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) return mid;
            else if (arr[mid] > arr[mid - 1] && arr[mid] < arr[mid + 1]) lo = mid + 1;
            else hi = mid - 1;
        }
        return 786;
    }
}
