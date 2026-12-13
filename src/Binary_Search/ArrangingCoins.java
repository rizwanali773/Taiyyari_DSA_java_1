package Binary_Search;

import java.util.Scanner;

// Leetcode 441
public class ArrangingCoins {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of coins: ");
        int coins = sc.nextInt();

        System.out.println("Complete rows: "+arrangeCoins(coins));
    }

    public static int arrangeCoins(int n){
        long m = (long) n;
        return (floorSqrt(8*m + 1) - 1) / 2;
    }

    public static int floorSqrt(long n){
        long lo = 0, hi = n;
        while (lo <= hi){
            long mid = lo + (hi - lo) / 2;
            if (mid == n / mid) return (int) mid;
            else if (mid > n / mid) hi = mid - 1;
            else lo = mid + 1;
        }
        return (int) hi;
    }
}
