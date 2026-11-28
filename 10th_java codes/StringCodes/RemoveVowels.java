import java.util.Scanner;

public class RemoveVowels {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String st1 = new String();
        System.out.println("Enter the string");
        st1 = in.nextLine();

        String st = new String();
        st = "";
        char ch;

        for (int i = 0; i < st1.length(); i++) {
            ch = st1.charAt(i);
            if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u' &&
                    ch != 'A' && ch != 'E' && ch != 'I' && ch != 'O' && ch != 'U')
                st += ch;
        } // loop
        System.out.println(st);
    }
}
