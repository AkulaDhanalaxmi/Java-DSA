package twodarrayss;

public class maxrowsum {
    public static void main(String[] args){
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int rmax=0;
        for(int j=0;j<a[0].length;j++){
            rmax+=a[0][j];
            
        }

        for (int i = 0; i < a.length; i++) { 
            int sum=0;    
            for (int j = 0; j < a[i].length; j++) {
                sum+=a[i][j];
            }
            if(sum>rmax){
                rmax=sum;
            }
            System.out.println("Sum of row " + i + ": " + sum);
        }
        System.out.println("Maximum row sum is: " + rmax);
    }
    
}
