package twodarrayss;

public class rowwise {
    
    public static void main(String[] args) {
        int[][] a = {
            {3, 5, 9},
            {1, 6, 4},
            {8, 2, 7}
        };


        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
