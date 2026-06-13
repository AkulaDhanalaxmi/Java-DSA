package twoarrays.twopointer;

public class findtarget {

    public static void main(String[] args) {

        int[][] matrix = {
            {1, 4, 7, 11},
            {2, 5, 8, 12},
            {3, 6, 9, 16},
            {10, 13, 14, 17}
        };

        int target = 9;

        int row = 0;
        int col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {

            if (matrix[row][col] == target) {
                System.out.println("Found at (" + row + ", " + col + ")");
                return;
            } 
            else if (matrix[row][col] > target) {
                col--;      // move left
            } 
            else {
                row++;      // move down
            }
        }

        System.out.println("Not found");
    }
}

    

