public class frequency {

    public static void main(String[] args) {

        int[] a = {1, 2, 3, 4, 2, 3};

        for (int i = 0; i < a.length; i++) {

            // skip already counted elements
            boolean alreadyCounted = false;
            for (int k = 0; k < i; k++) {
                if (a[i] == a[k]) {
                    alreadyCounted = true;
                    break;
                }
            }
            if (alreadyCounted) {
                continue;
            }

            int count = 0;
            for (int j = 0; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }

            System.out.println(a[i] + " occurs " + count + " times");
        }
    }
}

    

