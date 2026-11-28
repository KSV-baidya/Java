// Input two strings and determine whether they are equal, equal ignoring case, or which comes first alphabetically.
// equals(), equalsIgnoreCase(), compareTo(), compareToIgnoreCase()

import java.util.Scanner;

public class CompareTwoStrings {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String st1 = new String();
        System.out.println("Enter the first name");
        st1 = in.nextLine();
        String st1_ = new String();
        st1_ = st1.trim();

        String st2 = new String();
        System.out.println("Enter the last name");
        st2 = in.nextLine();
        String st2_ = new String();
        st2_ = st2.trim();
 //.equals at non ignoring
        boolean b1 = st1_.equals(st2_);
        if (b1 != false)
            System.out.println("Two Strings are equal at non ignoring case");
        else
            System.out.println("Two Strings are not equal at non ignoring case");
        System.out.println();

        //.equals at ignoring
        boolean b2 = st1_.equalsIgnoreCase(st2_);
        if (b2 != false)
            System.out.println("Two Strings are equal at ignoring case");
        else
            System.out.println("Two Strings are not equal at ignoring case");
        System.out.println();

        //.compare at non ignoring
        int b3 = st1_.compareTo(st2_);
        if (b3 < 0)
            System.out.println("First String is smaller at non ignoring case");
        else if (b3 > 0)
            System.out.println("Second string is smaller at non ignoring case");
        else
            System.out.println("Both are same at non ignoring case");
        System.out.println();

        //.compareTo at ignoring
        int b4 = st1_.compareToIgnoreCase(st2_);
        if (b3 < 0)
            System.out.println("First String is smaller at  ignoring case");
        else if (b3 > 0)
            System.out.println("Second string is smaller at ignoring case");
        else
            System.out.println("Both are same at  ignoring case");
        System.out.println();

    }
}
