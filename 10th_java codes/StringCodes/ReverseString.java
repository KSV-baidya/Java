

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String st = new String();
        System.out.println("Enter the string");
        st = in.nextLine();

        String st1 = new String();
        char ch = ' ';

        int n = st.length();
        for (int i = n-1; i >= 0; i--) {
            ch = st.charAt(i);
            st1 += ch;
        }

        System.out.println("The reverse is : ");
        System.out.println(st1);
    } // mains
}
