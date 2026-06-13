package Strings.sentences;

public class longestword {
    public static void main(String[] args){
           String s="Iam puppy";
           String[] a=s.split(" ");
           String l=a[0];
           for(int i=0;i<a.length;i++){
            if(a[i].length()>l.length()){
                l=a[i];
            }
           }
              System.out.println(l);
    }
    
}
