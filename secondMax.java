public class secondMax {
    public static void main(String[] args) {
        int[] a={1,3,5,9,12};
        int max=a[0];
      
        int k=0;
        int min=a[0];
        int m=0;
       
        for (int i = 1;i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
                k=i;
            }
            else if(a[i]<min){
                min=a[i];
                m=i;
            }
           
        }
        int smax=a[0];
        int smin = (m == 0) ? a[1] : a[0];

        for (int i = 1; i < a.length; i++) {
            if (i != k && a[i] > smax) {
                smax = a[i];
            }
            else if(i!=m && a[i]<smin && a[i]!=min){
                smin=a[i];
            }
        }
        System.out.println("Max: " + max);
        System.out.println("Second Max: " + smax);
        System.out.println("Min: " + min);
        System.out.println("Second Min: " + smin);
          
        
    }
    
    
}
