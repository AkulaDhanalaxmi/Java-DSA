public class countduplicates {
    public static void main(String[] args) {

        int[] a = {1, 2, 2, 3, 4,4,5,6,6,1};
        int count = 0;

        for (int i = 1; i < a.length; i++) {
            if (a[i] == a[i - 1]) {
                count++;
            }
        }

        System.out.println(count);
    }
}
