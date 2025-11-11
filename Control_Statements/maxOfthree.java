package JAVALAB;
import java.util.*;
public class maxOfthree {
    public static void main(String[] args){
        System.out.print("enter first number ");
        Scanner one =new Scanner(System.in);
        int a=one.nextInt();

        System.out.print("enter second number ");
        Scanner two =new Scanner(System.in);
        int b=two.nextInt();

        System.out.print("enter third number ");
        Scanner three =new Scanner(System.in);
        int c=three.nextInt();
        if (a>b & a>c) {
            System.out.print("A is greater");
        }
        else if (b>a & b>c){
            System.out.print("B is greater ");
        }

        else {
            System.out .print("C is greater");
        }
    }
}
