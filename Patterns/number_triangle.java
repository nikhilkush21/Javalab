package JAVALAB.Patterns;

public class number_triangle{
    public static void main(String[] args){
        int i,j,m=1;
        for(i=1 ; i<=4 ; i++){
            for (j=1 ; j<=i ; j++){
                System.out.print(m+" ");
                m++;
            }
            System.out.println();
        }
    }
}