import java.util.Scanner;

public class PalindromeString {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String st = new String();
        System.out.println("Enter the string");
        st = in.nextLine();

        //conversion to lowercase
        String st1 = new String();
        st1 = st.toLowerCase();

        //Rotating string 
        String st2 = new String();
        char ch = ' ';
        int n = st.length();
        for (int i = n - 1; i >= 0; i--) {
            ch = st.charAt(i);
            st2 += ch;
        }

        //checking 
        if (st1.equals(st2))
            System.out.println("Palindrome");
        else
            System.out.println("Not palindrome ");
    }
}
