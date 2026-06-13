public class zerolast {
    public static void main(String[] args){
        int[] a={0,0,2,0,3};
        int b=a.length;
        int [] c=new int[b];
        int k=0;
        for(int i=0;i<b;i++){
            if(a[i]!=0){
                c[k]=a[i];
                k++;
            }
           
        }
        for(int i=0;i<c.length;i++){
            System.out.println(c[i]);
        }


    }
    
}

