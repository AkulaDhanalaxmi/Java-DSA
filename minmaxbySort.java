import java.util.Arrays;
public class minmaxbySort {
    public static void main(String[] args) {
    int[] a={5,6,9};
    Arrays.sort(a);
    System.out.println("Max: " + a[a.length-1]);
    System.out.println("Min: " + a[0]);

    }
    
}
