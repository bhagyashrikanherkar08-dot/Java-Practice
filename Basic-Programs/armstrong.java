//find whether the number is Armstrong

public class armstrong {
    public static void main(String[] args) {
          int no=1636;
          int save=no;
          int  count=0;

          //count number of digits
          while(no>0) {
            count++;
            no=no/10;
          }
          no=save;
          int sum=0;
          int rem;

          //Armstrong logic
          while(no>0) {
            rem=no%10;
            sum=sum+(int)Math.pow(rem, count);
            no=no/10;
          }
          //check armstrong 
          if(sum==save) {
            System.out.println(save+ "is an Armstrong number.");
          } else{
            System.out.println(save+ "is not an Armstrong number.");
          }
    }
    
}