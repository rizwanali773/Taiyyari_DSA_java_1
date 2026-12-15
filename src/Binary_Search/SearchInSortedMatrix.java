package Binary_Search;

import java.util.Scanner;

public class SearchInSortedMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.out.print("Enter "+cols+" elements in "+(i+1)+"th row: ");
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        int target;
        System.out.print("Enter element to be found: ");
        target = sc.nextInt();
        int index = searchMatrix(matrix, target);

        if (index == -1) {
            System.out.println(target+" is not found");
        } else {
            System.out.println(target+" is found at: ("+index/cols+", "+index%cols+")");
        }
    }

    public static int searchMatrix(int[][] mat, int x){
        int rows = mat.length, cols = mat[0].length;
        int lo = 0, hi = rows*cols - 1;
        while (lo <= hi){
            int mid = (lo + hi) / 2;
            int midRow = mid/cols, midCol = mid%cols;
            if (mat[midRow][midCol] == x) return mid;
            else if (mat[midRow][midCol] > x) hi = mid - 1;
            else lo = mid + 1;
        }
        return -1;
    }

}
