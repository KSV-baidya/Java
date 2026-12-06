// Calculate and display the following:    TAKE A 4x4 matrix 
//       1. Sum of all elements in each individual row.
//       2. Sum of all elements in each individual column.
//       3. Sum of the left diagonal elements.
//       4. Sum of the right diagonal elements.

import java.util.Scanner;

public class PatternCalc_2D {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[][] arr = new int[4][4];

        // array input
        System.out.println("Enter the elements of the array ");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = in.nextInt();
            }
        } // input done

        // Switch case statements

        System.out.println("Enter 1 for sum of all elemnets in each individual row");
        System.out.println("Enter 2 for sum of all elemnets in each individual column");
        System.out.println("Enter 3 for sum of left diagonal elements");
        System.out.println("Enter 1 for sum of right diagonal elements");
        int s = in.nextInt();
        switch (s) {
            case 1:
                System.out.println("Enter which row sum u want from 1 to 4");
                int r1 = in.nextInt();
                r1--;
                System.out.println(row(arr, r1));
                break;
            case 2:
                System.out.println("Enter which column sum u want from 1 to 4");
                int c1 = in.nextInt();
                c1--;
                System.out.println(col(arr, c1));
                break;
            case 3:
                System.out.println(left_diagonal(arr));
                break;
            case 4:
                System.out.println(right_diagonal(arr));
                break;
            default:
                System.out.println("Wrong input");
        }

    }// mains

    static int row(int[][] arr, int r1) {
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            sum += arr[r1][i];
        }
        return sum;
    }

    static int col(int[][] arr, int c1) {
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            sum += arr[i][c1];
        }
        return sum;
    }

    static int left_diagonal(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i == j)
                    sum += arr[i][j];
            }
        }
        return sum;
    }

    static int right_diagonal(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i + j == 3)
                    sum += arr[i][j];
            }
        }
        return sum;
    }
}