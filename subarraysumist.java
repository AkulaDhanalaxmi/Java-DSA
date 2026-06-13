public class subarraysumist {
    public static void main(String[] args) {
         int[]a={1,2,3,4};
         int t=10;
        for(int i=0;i<a.length;i++){
            String sub=" ";
            int sum=0;
            for(int j=i;j<a.length;j++){
                sub+=a[j]+" ";
                sum+=a[j];
                if(sum==t){
                    System.out.println("Subarray with target sum "+t+" found: "+sub);
                }
                
            }
        }
        
    }
    
}
