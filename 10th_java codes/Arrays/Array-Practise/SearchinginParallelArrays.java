//     Accept a student's name and search for it.
//     If found, display the corresponding marks; otherwise, display an appropriate message.
//     This develops the parallel-array searching concept tested in 2016.

import java.util.Scanner;

public class SearchinginParallelArrays {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the number of students whose marks is wished to be entered ");
        int n = in.nextInt();
        in.nextLine();

        int[] arr = new int[n];
        String[] names = new String[n];

        System.out.println("Enter the names of the students nd ther marks simultaneously ");
        for (int i = 0; i < n; i++) {
            names[i] = in.nextLine();
            arr[i] = in.nextInt();
            in.nextInt(); // to clear the leftover newline
        }

        // conerting each String into trimmed nd lower-cased form
        for (int i = 0; i < n; i++) {
            names[i] = names[i].trim().toLowerCase();
        }

        System.out.println("Enter the name of the student whose marks is needed to be searched");
        String st = in.nextLine();
        String st1 = st;
        st = st.trim().toLowerCase();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (names[i].equals(st)) {
                System.out.println("The student " + st1 + " receied " + arr[i]);
                found = true;
                break;
            }

        }
        if (found != true)
            System.out.println("Enter the correct name");
    } // mains
}
