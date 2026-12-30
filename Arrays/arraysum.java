//sum of array elements
import java.util.Scanner;
public class arraysum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[][]=new int[3][3];
        int a,b;
        System.out.println("Enter 2D arrays elements: ");
        for(a=0;a<3;a++ ) {
            for(b=0;b<3;b++ ) {
              arr[a][b]=sc.nextInt();
             
            }
        }
        System.out.println("2D Arrays elements; ");
        for (a=0;a<3;a++ ) {
            for (b=0;b<3;b++ ) {
                System.out.println(arr[a][b]+" ");
            }
            System.out.println();
             sc.close();
        }
    }
}
