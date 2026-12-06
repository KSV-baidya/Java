
// Count the Occurrence of a Particular String:

// Write a Java program to accept the designations of 100 employees and store them in a single-dimensional String array.
// Accept a particular designation from the user and search for its occurrence in the array. 
// Count and display the total number of employees having that designations

import java.util.Scanner;

public class CountOccurrence_ofaParticularString {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the limit of the array");
        int n = in.nextInt();
        String arr[] = new String[n];

        // array input
        System.out.println("Enter the elements of the array ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.next();
        }

        // changing all the elements to the trimmed nd lowercased version
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i].trim().toLowerCase();
        }

        // input of the string
        String st = new String();
        st = in.next();
        st = st.trim().toLowerCase();
        int l = 0; // to count the number of occurances

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == st)
                l++;
        }

        System.out.println("The number of occurances of " + st + " is " + l);
    }// mains
}
