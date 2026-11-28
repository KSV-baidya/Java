// Input an email address and extract the username and domain separately.

import java.util.Scanner;

public class Email_Extractor {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String st1 = new String();
        System.out.println("Enter the Email to extract both the name nd the domain");
        st1 = in.nextLine();
        String st = new String();
        st = st1.trim();

        String st2 = new String(); // username
        String st3 = new String(); // doamin name
        char ch = ' ';

        // Username
        for (int i = 0; i < st.length(); i++) {
            ch = st.charAt(i);
            if (ch == '@')
                break;

            st2 += ch;
        }
        System.out.println(st2 + " is the username");

        //Domain name 
        int p = st.indexOf('@');
        st3 = st.substring(p + 1);
        System.out.println(st3 + " is the domain name ");

    }// mains
}
