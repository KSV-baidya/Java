// QUESTION -- Input a string and a character. Find its frequency and first and last positions.

import java.util.Scanner;

public class CharacterFrequency {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String st1 = new String();
        System.out.println("Enter the string");
        st1 = in.nextLine();
        System.out.println("Enter the character");
        char ch = in.next().charAt(0);
        ch = Character.toLowerCase(ch);

        String st = new String();
        st = st1.toLowerCase();

        int f = 0;
        int fp = st.indexOf(ch);
        int lp = st.lastIndexOf(ch);

        for (int i = 0; i < st.length(); i++) {
            char ch1 = st.charAt(i);
            if (ch1 == ch)
                f++;
        }

        System.out.println("Frequency = " + f);
        System.out.println("first position = " + fp+1);
        System.out.println("Last position = " + lp+1);
    }
}
