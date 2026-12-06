//This program both checks if its a sorted array 
// if not, it sorts the array for the binary search to worrk since it only does for a sorted array 

import java.util.Scanner;

public class BinarySearching_WorksOnUNSORTEDarray {

    // Searching - in binary method
    static int BS(int arr[], int target) {
        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {
            int mid = e - (e - s) / 2;
            if (target == arr[mid])
                return mid;
            else if (target > arr[mid])
                s = mid + 1;
            else
                e = mid - 1;
        }
        return -1;
    }

    // sorting
    static void BinarySorting(int arr[]) {
        int n = arr.length - 1;
        boolean swapped;
        for (int i = 0; i < n; i++) {
            swapped = false;
            for (int j = 0; j < n - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
    }// sorting function

    // Main method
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

        // Checking whether it is a sorted array or not -- Ascending order
        boolean sorted;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) { // ie it is in the descending order
                BinarySorting(arr);
            }
        }
        System.out.println("Enter the target element ");
        int target = in.nextInt();

        int res = BS(arr, target);
        if (res != -1)
            System.out.println("The element is found at index " + res);
        else
            System.out.println("The element is nt found in teh array ");

    }// mains
}
