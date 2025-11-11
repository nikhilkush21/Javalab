import java.util.Scanner;

public class digitSum {
    public static void main(String[] args) {
        int a,c = 0;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value:");
        a = sc.nextInt();
        int original = a;

        while (a > 0) {
            c = c + (a % 10);
            a = a / 10;
        }

        System.out.println(c);
}
}