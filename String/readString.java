//wap to read two string from user and perform following operations on a string.
//i.  Find out the substring from the string S1.
//ii.  To check the string S1 and S2 are equal or not.(To check the equality of string S1 and S2).
//iii. To concatenate string S2 with S1.
//iv.  To find out a character from a string S2.
//v.   To find out the length of a string S1.

package JAVALAB.String;
 
import java.util.Scanner;
 
public class readString {
    public static void main(String[] args) {
        String S1, S2;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first string:");
        S1 = sc.nextLine();

        System.out.println("Enter the second string:");
        S2 = sc.nextLine();

        String S3=S1.substring(2);
        System.out.println("The substring of first string is: " + S3);

//        if (S1.equals(S2)) {
//            System.out.println("The two strings are equal.");
//        } else {
//            System.out.println("The two strings are not equal.");
//        }
        boolean S4=S1.equals(S2);
        System.out.println(S4);

        String S5= S1.concat(S2);
        System.out.println("The concatenated string is: " + S5);

        Character S6= S2.charAt(2);
        System.out.println(S6);

        int S7=S1.length();
        System.out.print(S7);

    }
}