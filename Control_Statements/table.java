import java.util.Scanner;
class table{
    public static void main(String[] args){
        int a,i,b;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of table");
        a=sc.nextInt();
        for(i=1;i<11;i++){
            b=a*i;
            System.out.print(a+"*"+i+"="+b);
            System.out.println();
        }
    }
}
