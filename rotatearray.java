public class rotatearray {
    public static void main(String[] args){
        int[] a={1,2,3,4};
        int[] b={4,5,6,7};
       
        int f=a[0];
        for(int i=0;i<a.length-1;i++){
            a[i]=a[i+1];
          
        }
        a[a.length-1]=f;
        
        System.out.println("left  rotation:"); 
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
        System.out.println("right rotation:");
        int l=b[b.length-1];

        for(int i=b.length-1;i>0;i--){
            b[i]=b[i-1];
        }
        b[0]=l;
        for(int i=0;i<b.length;i++){
            System.out.println(b[i]);
        }

    }
    
}
