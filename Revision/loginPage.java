package JAVALAB.Revision;
import java.util.Scanner;
public class loginPage {
    public static void main(String[] args){
        int password;
        boolean accessGranted = false;

        int i=1;
        Scanner sc=new Scanner(System.in);
        while(i<=3){
            System.out.println("Enter password");
            password=sc.nextInt();
            if(password==4545){

                System.out.print("Access Granted: ");
                accessGranted=true;
                break;
            }
            i++;
        }
        if (accessGranted==true){
            System.out.print("LOGGED IN");

        }
        else{
            System.out.print("LOCKED");
        }

    }
}
