package Strings.sentences;

public class reversesentence {
    public static void main(String[] args){
        String s="Iam puppy";
        String[] a=s.split(" ");
        for(int i=a.length-1;i>=0;i--){
            System.out.println(a[i]);
        }
    }
    
}
