import java.util.Scanner;

public class Sum_allElements_2dArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the number of rows of the array");
        int r = in.nextInt();
        System.out.println("Enter the number of elements in each row");
        int c = in.nextInt();
        int[][] arr = new int[r][c];

        // array input
        System.out.println("Enter the elements of the array ");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = in.nextInt();
            }
        }

        int sum = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                sum += arr[i][j];
            }
        }
        System.out.println("The sum is: " + sum);
    }// mains
}
