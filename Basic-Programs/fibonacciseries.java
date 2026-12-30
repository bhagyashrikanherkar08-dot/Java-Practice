//4]print fibonacci series

public class fibonacciseries {
    public static void main(String[] args) {

        int a = 3;
        int b = 5;
        int c;

        for (int i = 1; i <= 10; i++) {

            System.out.print(a + " ");

            c = a + b;
            a = b;
            b = c;
        }
    }
}
    
