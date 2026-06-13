public class dupliactesunsort {
  
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 4, 2, 3};

        System.out.println("Duplicate elements:");

        for (int i = 0; i < a.length; i++) {

            // check if already processed
            boolean alreadyChecked = false;
            for (int k = 0; k < i; k++) {
                if (a[i] == a[k]) {
                    alreadyChecked = true;
                    break;
                }
            }
            if (alreadyChecked) continue;

            int count = 1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }

            if (count > 1) {
                System.out.println(a[i]);
            }
        }
    }
}


