//reverse array

import java.util.Arrays;
public class arrayreverse {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        int i,j,temp;
        for(i=0,j=arr.length-1;i<j;i++,j--) {
            temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
        System.out.println(Arrays.toString(arr));

    }
}

//output
//{9,8,7,6,5,4,3,2,1}