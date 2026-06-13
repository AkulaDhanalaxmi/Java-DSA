package Strings;

public class vcdcount {
    public static void main(String[] args){
        String s="Welcome to 2024!";
        int vcount=0;
        int ccount=0;
        int digitcount=0;
        int space=0;
        int p=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')){
                ch=Character.toLowerCase(ch);
                if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                    vcount++;
                }
                else{
                    ccount++;
                }
            }
            else if(ch>='0' && ch<='9'){
                digitcount++;
            }
            else if (ch==' '){
                space++;

            }
            else{
                p++;
            }

        }
        System.out.println("Vowels: "+vcount);
        System.out.println("Consonants: "+ccount);
        System.out.println("Digits: "+digitcount);
        System.out.println("Spaces: "+space);
        System.out.println("Special: "+p);
    }
    
}
