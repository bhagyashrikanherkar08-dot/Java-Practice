//2] find sum of even numbers from 1 to 40

public class sumeven {
    public static void main(String[] args) {

        int sum = 0;

        for (int i = 1; i <= 40; i++) {

            if (i % 2 == 0) {
                sum = sum + i;
            }
        }

        System.out.println("Sum = " + sum);
    }
}
    
