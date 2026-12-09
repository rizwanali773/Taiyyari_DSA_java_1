package Binary_Search;

import java.util.ArrayList;
import java.util.Scanner;

public class FirstAndLastOccurrenceInSorted {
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

        ArrayList<Integer> al = findFirstAndLastOccurrence(arr, target);

        if (al.get(0) == -1 || al.get(1) == -1) {
            System.out.println(target+" is not found");
        } else {
            System.out.println(target+" is found at indices: "+al);
        }
    }

    public static ArrayList<Integer> findFirstAndLastOccurrence(int[] arr, int k){
        ArrayList<Integer> al = new ArrayList<>();
        al.add(-1);
        al.add(-1);

        // Finding first occurrence
        int lo = 0, hi = arr.length - 1, idx = -1;
        while (lo <= hi){
            int mid = (lo + hi) / 2;
            if (arr[mid] < k)
                lo = mid + 1;
            else if (arr[mid] > k)
                hi = mid - 1;
            else { //arr[mid] == tar
                idx = mid;
                al.set(0, idx);
                hi = mid - 1;
            }
        }

        //Finding last occurrence
        lo = 0; hi = arr.length - 1; idx = -1;
        while (lo <= hi){
            int mid = (lo + hi) / 2;
            if (arr[mid] < k)
                lo = mid + 1;
            else if (arr[mid] > k)
                hi = mid - 1;
            else { //arr[mid] == tar
                idx = mid;
                al.set(1, idx);
                lo = mid + 1;
            }
        }

        return al;
    }
}
