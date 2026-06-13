public class deletearray {
    public static void main(String[] args){
        int[] a={1,2,3,4,5};
        int in=2;
        int[] b=new int[a.length-1];
        for(int i=0;i<in;i++){
            b[i]=a[i];

        }
        for(int i=in;i<b.length;i++){
            b[i]=a[i+1];
        }
        for(int i=0;i<b.length;i++){
            System.out.println(b[i]);
        }
    }
    
}
