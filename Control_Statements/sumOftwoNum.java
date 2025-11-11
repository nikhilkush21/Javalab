package JAVALAB;
import java.util.Scanner;
public class sumOftwoNum {
    public static void main(String[] args){
        System.out.print("Enter number");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        System.out.print("Enter number");
        Scanner cs=new Scanner(System.in);
        int num2=cs.nextInt();
        int result = num+num2;
        System.out.print("Sum of two numbers: "+ result);

    }

}
