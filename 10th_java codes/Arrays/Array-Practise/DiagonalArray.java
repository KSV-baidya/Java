//Norm is when the sum of left diagonal of aray is equal to its right diagonal
// SQUARE MATRIX  

import java.util.Scanner;

public class DiagonalArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the number of rows nd columns of the array");
        int r = in.nextInt();
        int[][] arr = new int[r][r];

        // array input
        System.out.println("Enter the elements of the array ");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++) {
                arr[i][j] = in.nextInt();
            }
        }
        if (left_diagonal(arr, r) == right_diagonal(arr, r))
            System.out.println("It is a Diagonal array");
        else
            System.out.println("It is not a Diagonal array ");
    }// mains

    static int left_diagonal(int[][] arr, int r) {
        int sum = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++) {
                if (i == j)
                    sum += arr[i][j];
            }
        }
        return sum;
    }

    static int right_diagonal(int[][] arr, int r) {
        int sum = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < r; j++) {
                if (i + j == r-1)
                    sum += arr[i][j];
            }
        }
        return sum;
    }
}
