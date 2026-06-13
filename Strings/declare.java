package Strings;
import java.util.Scanner;
public class declare {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String z=sc.next();
        String s="Puppy";
        System.out.println(s);
        for(int i=0;i<s.length();i++){
            System.out.println(s.charAt(i));
        }
        String s1=s.toUpperCase();
        String s2=s.toLowerCase();
        int l=s.length();
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(l);
        System.out.println(s1.charAt(0));


    }
    
}
