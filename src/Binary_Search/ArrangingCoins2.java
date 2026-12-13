package Binary_Search;

import java.util.Scanner;

public class ArrangingCoins2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of coins: ");
        int coins = sc.nextInt();

        System.out.println("Completely filled rows: "+arrangeCoins(coins));
    }

    public static int arrangeCoins(int n){
        long lo = 0, hi = n, ans = 0;
        while (lo <= hi){
            long k = lo + (hi - lo) / 2;
            long m = k * ( k + 1) / 2;
            if (m == n) return (int) k;
            else if (m > n) {
                hi = k - 1;
            }
            else {
                ans = k;
                lo = k + 1;
            }
        }
        return (int) ans;
    }
}
