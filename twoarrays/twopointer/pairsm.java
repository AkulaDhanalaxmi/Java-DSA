package twoarrays.twopointer;


        public class pairsm {
    public static void main(String[] args) {

        int[][] matrix = {
            {1, 4, 7},
            {2, 5, 8},
            {3, 6, 9}
        };

        int K = 13;

        int r1 = 0;
        int c1 = matrix[0].length - 1;   // top-right

        int r2 = matrix.length - 1;
        int c2 = 0;                      // bottom-left

        while (r1 < matrix.length && c1 >= 0 && r2 >= 0 && c2 < matrix[0].length) {

            int sum = matrix[r1][c1] + matrix[r2][c2];

            if (sum == K) {
                System.out.println("Pair found: " +
                        matrix[r1][c1] + " and " + matrix[r2][c2]);
                return;
            }
            else if (sum > K) {
                c1--;   // decrease sum
            }
            else {
                c2++;   // increase sum
            }
        }

        System.out.println("No pair found");
    }
}

    
