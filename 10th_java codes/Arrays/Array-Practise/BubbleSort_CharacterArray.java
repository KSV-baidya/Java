// Write a Java program to accept 10 characters from the user and store them in a single-dimensional character array.

// Arrange the characters in ascending order of their ASCII values using the Bubble Sort technique.
// Display the original array and the sorted array separately.

import java.util.Scanner;

public class BubbleSort_CharacterArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the limit of the array ");
        int n = in.nextInt();

        System.out.println("Enter the characters for the array ");
        char[] arr = new char[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.next().charAt(0);
        }
        sorting(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    } // mains

    static void sorting(char[] arr) {
        int n = arr.length - 1; // Indexing will start from 0-th index
        boolean swapped;
        for (int i = 0; i < n ; i++) {
            swapped = false;
            for (int j = 0; j < n - i; j++) {
                if ((int)arr[j] > (int) arr[j + 1]) {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
    } // method
}
