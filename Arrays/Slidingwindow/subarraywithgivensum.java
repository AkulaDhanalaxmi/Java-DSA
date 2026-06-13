package Arrays.Slidingwindow;

public class subarraywithgivensum {

    public static void main(String[] args) {

        int[] arr = {1, 4, 20, 3, 10, 5};
        int K = 33;

        int i = 0;
        int sum = 0;

        for (int j = 0; j < arr.length; j++) {
            sum += arr[j];

            while (sum > K) {
                sum -= arr[i];
                i++;
            }

            if (sum == K) {
                System.out.println("Subarray found from index "
                                   + i + " to " + j);
                return;
            }
        }

        System.out.println("No subarray found");
    }
}

    

