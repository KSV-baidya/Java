import java.util.Scanner;

public class Longest_Shortest_word {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String st1 = new String();
        System.out.println("Enter the string");
        st1 = in.nextLine();
        String st = st1.trim();
        st = st.concat(" ");

        String word = " ";
        String largest = " ", smallest = " ";
        char ch = ' ';
        int max = 0, min = 999;

        for (int i = 0; i < st.length(); i++) {
            ch = st.charAt(i);

            if (ch != ' ')
                word += ch;
            else {
                if (word.length() > max) {
                    max = word.length();
                    largest = word;
                }
                if (word.length() < min) {
                    min = word.length();
                    smallest = word;
                }
                word = " ";
            }
        }

        System.out.println("Largest = " + largest);
        System.out.println("Smallest = " + smallest);

    }// mains
}
