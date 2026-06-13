public class insertarray {
    public static void main(String[] args){
        int[] a={1,2,3,4,5};
        int val=20;
        int[] b=new int[a.length+1];
        int in=2;
      
        for(int i=0;i<in;i++){
            b[i]=a[i];
        }
        b[in]=val;
        for(int i=in+1;i<=a.length;i++){
            b[i]=a[i-1];
     }
        for(int i=0;i<b.length;i++){
            System.out.println(b[i]);
    }
    }
    
}