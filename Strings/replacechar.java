package Strings;

public class replacechar {
    public static void main(String[] args){
        String s="puppy";
        int in=2;
        char a='r';
        String z=s.substring(0,in)+a+s.substring(in+1);
        System.out.println(z);
    }
    
}
