// WAP to read two string and compare these two strings with the help of functions
// then after convert first string into uppercase and second string into lower case then print both string.

package JAVALAB.String;

public class twoString {
    public static void main (String[] args){
        String str1 = "Hello World";
        String str2 = "hello world";

        if (str1.equals(str2)) {
            System.out.println("The two strings are equal.");
        } else {
            System.out.println("The two strings are not equal.");
        }
    }
}
