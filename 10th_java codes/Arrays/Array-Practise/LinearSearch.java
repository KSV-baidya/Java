import java.util.Scanner;

public class LinearSearch {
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
        System.out.println("Enter which number to search");
        int search = in.nextInt();

        int result = LS(arr, search);
        if (result == -1)
            System.out.println("The element is not found inside the array");
        else
            System.out.println("The index that the element is found at " + (result + 1));
    }// mains

    static int LS(int[] arr, int search) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == search)
                return i;
        }
        return -1;
    }

}
