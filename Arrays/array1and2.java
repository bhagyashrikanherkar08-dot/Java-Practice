public class array1and2 {
    public static void main(String[] args) {
        int a[]= {10,24,36,47,58,63};

        int first= Integer.MIN_VALUE;
        int second=Integer.MAX_VALUE;

        for(int b=0; b<a.length; b++) {
            if (a[b]>first)  {
                second=first;
                first=a[b];
            }
            else if (a[b]>second && a[b]!=first) {
                second=a[b];
            }
        }
        System.out.println("First Largest Number= "+first);
        System.out.println("Second Largest Number= "+second);
    }
    
}
