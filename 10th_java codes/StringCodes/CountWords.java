import java.util.Scanner;

public class CountWords {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String st1 = new String();
        System.out.println("Enter the string");
        st1 = in.nextLine();
        int words = 0;

        String st = st1.trim();
        char ch = ' ';
        for (int i = 0; i < st.length(); i++) {
            ch = st.charAt(i);

            if (ch == ' ')
                words++;

            if (st.charAt(i) == ' ' && st.charAt(i + 1) == ' ')
                words--;

        }
        System.out.println(words + 1);
    }
}
