public class rotatebyk {
    static void reverse(int[] a,int i,int j){
        while(i<j){
            int temp=a[i];
            a[i]=a[j];
            a[j]=temp;
            i++;
            j--;
        }
    }
    static void rotate(int[] a,int k){
        k=k%a.length;
        reverse(a,0,k-1);
        reverse(a,k,a.length-1);
        reverse(a,0,a.length-1);
    }
public static void main(String[] args){
    int[] a={1,2,3,4,5};
    rotate(a,3);
    for(int i=0;i<a.length;i++){
        System.out.println(a[i]);
    }
}
    
}

