public class duplicatesonly {
    public static void main(String[] args) {

        int[] a = {1, 1, 3, 4, 4};
        int j = 0;

        for (int i = 1; i < a.length; i++) {
            if (a[i] == a[i - 1]) {
                a[j] = a[i];
                j++;
            }
        }

        // print only duplicates
        for (int i = 0; i < j; i++) {
            System.out.println(a[i]);
        }
    }
}
