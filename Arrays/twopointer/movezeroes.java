package Arrays.twopointer;

public class movezeroes {

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};

        int j = 0;

        // move non-zero elements forward
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[j] = arr[i];
                j++;
            }
        }

        // fill remaining positions with 0
        while (j < arr.length) {
            arr[j] = 0;
            j++;
        }

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}

    

