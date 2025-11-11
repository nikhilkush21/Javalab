import java.util.Scanner;
class evenOdd {
    public static void main(String[] args) 
    {
      int a;
      Scanner sc= new Scanner(System.in);
      System.out.print("Enter a number: ");
      a=sc.nextInt();
      if (a%2==0){
          System.out.print("Even");
      }
      else{
          System.out.print("Odd");
      }
    }
}