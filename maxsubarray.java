public class maxsubarray {
    public static void main(String[] args) {
         int[]a={1,2,3,4};
         int t=a.length*(a.length+1)/2;
         int max=a[0];
         int s=0;
         int e=0;
         System.out.println("Total number of subarrays="+t);
        for(int i=0;i<a.length;i++){
            String sub=" ";
            int sum=0;
            
            
            for(int j=i;j<a.length;j++){
                sub+=a[j]+" ";
            
                System.out.println(sub);
                sum+=a[j];
                if(sum>max){
                    
                    max=sum;
                    s=i;
                    e=j;
                    
                }
               
                 
            }
            System.out.println("subarray sum starting at index "+i+" is "+sum);
        }
        System.out.println("Maximum subarray sum is "+max);
        System.out.print("The subarray is: ");
        for(int i=s;i<=e;i++){
            System.out.print(a[i]+" ");
        }
    }
    
}