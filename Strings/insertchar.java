package Strings;

public class insertchar {
    public static void main(String[] args){
        String p="puppy";
        char a='s';
        int in=3;
        String s=p.substring(0,in)+a+p.substring(in,p.length());
        System.out.println(s);
    }
    
}
