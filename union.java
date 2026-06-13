public class union {
    public static void main(String[] args){
          int[] a={1,2,2,3};
          int[] b={2,3,4,4};
          int[] c=new int[a.length+b.length];
          int k=0;
          for(int i=0;i<a.length;i++){
            boolean found=false;
            for(int j=0;j<k;j++){
                if(c[j]==a[i]){
                    found=true;
                    break;
                }
            }
          }

    }
  
    
}
