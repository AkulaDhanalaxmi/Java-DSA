package twodarrayss;

public class trace {
    public static void main(String[] args) {
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int trace = 0;
        for (int i = 0; i < a.length; i++) {
            trace += a[i][i];
        }

        System.out.println("Trace of the matrix: " + trace);
    }
    
}
