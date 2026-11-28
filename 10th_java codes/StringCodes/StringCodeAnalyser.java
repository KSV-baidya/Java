
import java.util.Scanner;

public class StringCodeAnalyser {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String st = new String();
        System.out.println("Enter the string");
        st = in.nextLine();

        int UPcase = 0;
        int LPcase = 0;
        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int Spaces = 0;
        char ch;
        int SPcase = 0;

        for (int i = 0; i < st.length(); i++) {
            ch = st.charAt(i);
            if (Character.isDigit(ch))
                digits++;
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E'
                    || ch == 'I'
                    || ch == 'O' || ch == 'U')
                vowels++;
            if (Character.isLetter(ch) && "aeiouAEIOU".indexOf(ch) == -1)
                consonants++;
            if (Character.isUpperCase(ch))
                UPcase++;
            if (Character.isLowerCase(ch))
                LPcase++;
            if (ch == ' ')
                Spaces++;
            if (!Character.isLetterOrDigit(ch) && ch != ' ')
                SPcase++;

        }
        System.out.println("Uppercase =" + UPcase);
        System.out.println("Lowercase =" + LPcase);
        System.out.println("Vowels =" + vowels);
        System.out.println("Consonent =" + consonants);
        System.out.println("Digits =" + digits);
        System.out.println("Spaces =" + Spaces);
        System.out.println("Special Case = " + SPcase);

    }
}
