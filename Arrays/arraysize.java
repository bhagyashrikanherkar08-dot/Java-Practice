//Sum of array

//question sum of even and odd numbers
import java.util.Scanner;
public class arraysize {
    public static void main(String[] args) {
        int arr[]=new int[20];
        int sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size: ");
        int n=sc.nextInt();
        System.out.println("enter array element: ");
       for (int i=0;i<n ;i++){
        arr[i]=sc.nextInt();
       }
       for(int i=0;i<n ;i++) {
        sum=sum+arr[i];
       }
       System.out.println("Sum of array elements: "+sum);
       sc.close();
    }
}
