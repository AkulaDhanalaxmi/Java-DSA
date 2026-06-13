package Strings;

public class palindrome {
    public static void main(String[] args){
    String a="madam";
    char[] ch=a.toCharArray();
 
    
    int i=0;
    int j=ch.length-1;
   while(i<j){
    char temp=ch[i];
    ch[i]=ch[j];
    ch[j]=temp;
    i++;
    j--;

   }
  
   String r=new String(ch);
   System.out.println(r);
  

  
  
   if(r.equals(a)){
    System.out.println("palindrome");
   }
   else{
    System.out.println("not palindrome");
   }

    
    
    
}
}
