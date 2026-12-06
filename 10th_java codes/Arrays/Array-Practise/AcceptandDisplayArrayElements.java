import java.util.Scanner;

public class AcceptandDisplayArrayElements {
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

        // Display
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

    }

}
