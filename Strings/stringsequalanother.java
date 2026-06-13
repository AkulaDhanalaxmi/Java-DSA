package Strings;

public class stringsequalanother {
   
    public static void main(String[] args){
        String s1="hello";
        String s2="hi";
        if(s1.length()==s2.length()){
            boolean y=true;
            for(int i=0;i<s1.length();i++){
                if(s1.charAt(i)!=s2.charAt(i)){
                    y=false;
                    break;

                }
            }
            if(y){
                System.out.println("Strings are equal");
            }
             else{
                System.out.println("Strings are not equal");
            }
        }
           
            else{
                System.out.println("Strings are not equal");
            }
        }
    
}
