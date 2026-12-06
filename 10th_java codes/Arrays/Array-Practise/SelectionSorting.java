import java.util.Scanner;

public class SelectionSorting {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the limit of the array");
        int n = in.nextInt();
        int arr[] = new int[n];

        // array input
        System.out.println("Enter the elements of the array ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
        SS(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }// mains

    static void SS(int[] arr) {
        int n = arr.length;
        int minIndex;
        for (int i = 0; i < n - 1; i++) {
            minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex])
                    minIndex = j;

            }
            if (minIndex != i) {
                int temp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = temp;
            }
        }
    }// sorting
}