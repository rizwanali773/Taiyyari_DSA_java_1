package Binary_Search;

import java.util.Scanner;

public class SquareRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Square root: "+floorSqrt(n));
    }

    public static int floorSqrt(int n){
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
