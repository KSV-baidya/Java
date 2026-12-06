import java.util.Scanner;

public class Sum_OneDigit_and_TwoDigitNumbers {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the limit of the array");
        int n = in.nextInt();
        int arr[] = new int[n];

        // array input
        System.out.println("Enter the elements of the array : only positive nd less than a 100 ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }

        // checking whether a value is negative
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                System.out.println("Enter all the values in positive");
                System.exit(0);
            }
            if (arr[i] > 99) {
                System.out.println("Enter value below 100 ");
                System.exit(0);
            }
        }
        // Adding each values
        int sum1 = 0;
        int sum2 = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 10)
                sum1 += arr[i];
            if (arr[i] >= 10)
                sum2 += arr[i];
        }
        System.out.println("The one digit sum is " + sum1);
        System.out.println("The two digit sum is " + sum2);
    }// mains
}