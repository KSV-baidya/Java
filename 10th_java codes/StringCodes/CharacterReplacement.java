
import java.util.Scanner;

public class CharacterReplacement {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String st1 = new String();
        System.out.println("Enter the string");
        st1 = in.nextLine();
        System.out.println("Enter the character to be replaced");
        char ch = in.next().charAt(0);
        System.out.println("Enter the character that to be replaced with ");
        char ch1 = in.next().charAt(0);

        String st = new String();
        st = st1.replace(ch, ch1);

        System.out.println(st);

    }
}
