//Input first name and surname, remove unnecessary outer spaces 
//and combine them into a full name without using the + operator.

import java.util.Scanner;

public class JoinTwoNames {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        
        

        String st1 = new String();
        System.out.println("Enter the first name");
        st1 = in.nextLine();
        String st1_ = new String();
        st1_ = st1.trim()  ;

        String st2 = new String();
        System.out.println("Enter the last name");
        st2 = in.nextLine();
        String st2_ = new String();
        st2_ = st2.trim();

        String st = new String();
        st = st1_.concat(" ").concat(st2_);
        System.out.println(st);
        
    }// mains
}
