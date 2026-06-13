package twodarrayss;

public class maxelement {
    public static void main(String[] args) {
        int[][] a = {
            {3, 5, 9},
            {1, 6, 4},
            {8, 2, 7}
        };

        int max = a[0][0];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] > max) {
                    max = a[i][j];
                }
            }
        }

        System.out.println("The maximum element in the array is: " + max);
    }

    
}
