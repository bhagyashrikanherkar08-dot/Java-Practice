// find min and max
public class arraymax {
    public static void main(String[] args) {
        int arr[]={103,56,189,567,784,976,267};
        int max=arr[0]; 
        int min=arr[0];
      for(int i=1;i<arr.length;i++) {
             if(max<arr[i]) {
                max=arr[i];
             }
             if(min>arr[i]) {
                min=arr[i];
             }
      }
            System.out.println("max value is: "+max);
            System.out.println("min value is: "+min);
    }
}