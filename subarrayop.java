public class subarrayop {
    public static void main(String[] args) {
         int[]a={1,2,3,4};
         int t=a.length*(a.length+1)/2;
         System.out.println("Total number of subarrays="+t);
        for(int i=0;i<a.length;i++){
            String sub=" ";
            for(int j=i;j<a.length;j++){
                sub+=a[j]+" ";
                System.out.println(sub);
            }
        }
        
    }
    
}
        
   