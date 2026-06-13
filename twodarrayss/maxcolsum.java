package twodarrayss;

public class maxcolsum {
     public static void main(String[] args){
        int[][] a = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int vsum=0;
        for(int i=0;i<a.length;i++){
            vsum+=a[i][0];
        }
        for (int i = 0; i < a[0].length; i++) { 
            int sum=0;    
            for (int j = 0; j < a.length; j++) {
                sum+=a[j][i];
            }
            if(sum>vsum){
                vsum=sum;
            }
            System.out.println("Sum of column" + i + ": " + sum);
        }
        System.out.println("Maximum column sum is: " + vsum);
    }
    
}
