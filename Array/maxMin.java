// WAP to store 5 elements in an array from the user and find out minimum and maximum in that array.

package JAVALAB.Array;
import java.util.Scanner;
public class maxMin{
    public static void main(String[] args) {
        int i,max,min;
        int arr[] = new int[5];
        Scanner sc = new Scanner (System.in);
        for (i=0;i<=4;i++){
            System.out.println("Enter value of array a");
        }
        min =arr[0];
        for (i=1;i<=4;i++){
            if (min>arr[i])
            {
            min=arr[i];
            }
        }
System.out.println(min);

//        for (int i = 1; i < arr.length; i++) {
//            if (arr[i] > max) {
//                max = arr[i];
//            }
//            if (arr[i] < min) {
//                min = arr[i];
//            }
//        }
        max=arr[0];
        for (i=1;i<=4;i++){
            if (max<arr[i]){
                max=arr[i];
            }
        }

        System.out.println("Maximum element is: " + max);
        System.out.println("Minimum element is: " + min);

        
    }
    }
