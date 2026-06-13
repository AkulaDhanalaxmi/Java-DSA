public class reverse {
    public static void main(String[] args){
        int[] a={5,4,3,2,1};
int i=0;
int j=a.length-1;
for(;i<j;i++,j--)    {
    int temp=a[i];
    a[i]=a[j];
    a[j]=temp;

}
 for(int k=0;k<a.length;k++){
            System.out.println(a[k]);
}
    }
}
       
    

