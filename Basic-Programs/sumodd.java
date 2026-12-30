public class sumodd {
    public static void main(String[] args) {

        int evensum = 0;
        int oddsum =0;

        for (int i = 1; i <= 25; i++) {

            if (i % 2 == 0) {
                evensum = evensum + i;
            }else{
                oddsum=oddsum+i;
            }
        }

        System.out.println("Sum of even numbers= " + evensum);
        System.out.println("Sum of odd numbers= " + oddsum);
    }
    
}
