package Strings.twopointer;

public class palindrome {
  
    public static void main(String[] args){
    String a="madam";
    char[] ch=a.toCharArray();
 
    
    int i=0;
    int j=ch.length-1;
    boolean f=true;
   while(i<j){
    if(ch[i]==ch[j]){
        i++;
        j--; 
        continue;
    }
    else{
        f=false;
        System.out.println("not palindrome");
        break;
    }


   }
   if(f){
    System.out.println("palindrome");
   }
      
  
   

    
    
    
}
}

    

