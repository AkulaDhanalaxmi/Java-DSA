package Strings.sentences;

public class printeachword {
    public static void main(String[] args){
        String s="Iam puppy";
        String[] a=s.split(" ");
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
    }
    
}
