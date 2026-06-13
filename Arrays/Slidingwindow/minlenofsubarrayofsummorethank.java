package Arrays.Slidingwindow;

public class minlenofsubarrayofsummorethank {
 
    public static void main(String[] args) {

        int[] arr = {2, 1, 5, 2, 3, 2};
        int K = 7;

        int i = 0;              // window start
        int sum = 0;
        int minLen = Integer.MAX_VALUE;

        for (int j = 0; j < arr.length; j++) {   // window end
            sum += arr[j];

            while (sum >= K) {
                minLen = Math.min(minLen, j - i + 1);
                sum -= arr[i];
                i++;
            }
        }

        if (minLen == Integer.MAX_VALUE) {
            System.out.println(0);
        } else {
            System.out.println(minLen);
        }
    }
}

    

