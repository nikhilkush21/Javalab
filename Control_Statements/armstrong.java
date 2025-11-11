import java.util.Scanner;  
public class armstrong  
{  
    public static void main(String args[])  
    {  
        int n, r, sum = 0;    
        Scanner sc = new Scanner(System.in);    
        System.out.print("Enter a number: ");    
        n = sc.nextInt();    
        int temp = n;    
        while (temp != 0)    
        {    
            r = temp % 10;    
            sum = sum + (r * r * r);    
            temp = temp / 10;    
        }    
        if (sum == n)    
            System.out.println(n + " is an Armstrong number.");    
        else    
            System.out.println(n + " is not an Armstrong number.");    
    }  
}
