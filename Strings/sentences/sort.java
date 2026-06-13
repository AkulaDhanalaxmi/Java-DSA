package Strings.sentences;

public class sort {
    public static void main(String[] args){
        String a="Iam puppy and my age is two";
        String[] b=a.split(" ");
        for(int i=0;i<b.length;i++){
            for(int j=i+1;j<b.length;j++){
                if(b[i].compareTo(b[j])>0){
                    String temp=b[i];
                    b[i]=b[j];
                    b[j]=temp;
                }
            }
        }
        for(int i=0;i<b.length;i++){
            System.out.print(b[i]+ " ");
        }
       
    }
    
}
