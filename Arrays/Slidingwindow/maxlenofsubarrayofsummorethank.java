package Arrays.Slidingwindow;

public class maxlenofsubarrayofsummorethank {
   public static void main(String[] args) {

        int[] arr = {2, 1, 5, 1, 3, 2};
        int K = 7;

        int i = 0;
        int sum = 0;
        int maxLen = 0;

        for (int j = 0; j < arr.length; j++) {
            sum += arr[j];

            while (sum > K) {
                sum -= arr[i];
                i++;
            }

            maxLen = Math.max(maxLen, j - i + 1);
        }

        System.out.println(maxLen);
    }
}

    
