import java.util.Scanner;
public class arrayswitch {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        //enter array size
        System.out.print("Enter size of array: ");
        int n=sc.nextInt();
        int arr[]=new int[n+1];
        
        //Enter array elements
        System.out.println("Enter array elements: ");
        for (int i=0;i<n;i++ ) {
            arr[i]=sc.nextInt();
        }
        //enter insertion location
        System.out.println("Enter location(0 to" +n+ "):");
        int loc=sc.nextInt();

        //enter element to insert
        System.out.println("Enter element: ");
        int key=sc.nextInt();
        
        //check valid location
        if(loc<0 || loc>n) {
            System.out.println("Invalid location!");
        }
        else {
            //shift elements to the right
            for (int i=n;i>=loc+1;i-- )
                 arr[i]=arr[i-1];
            }

         //Insert new element
        arr[loc]=key;

        //Display updated array
        System.out.println("Array after insertion: ");
        for(int i=0;i<=n;i++ ) { 
        System.out.println(arr[i]+" ");
        }
        
        sc.close();
    }
} 

// question rotate array
    
