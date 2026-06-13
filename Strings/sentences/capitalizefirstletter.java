package Strings.sentences;

public class capitalizefirstletter {
    public static void main(String[] args){
           String s="Iam puppy";
           String[] a=s.split(" ");
           for(int i=0;i<a.length;i++){
            String z=a[i];
            z = Character.toUpperCase(z.charAt(0)) + z.substring(1);
            System.out.print(z);
           }
           System.out.println();
    }

    
}
