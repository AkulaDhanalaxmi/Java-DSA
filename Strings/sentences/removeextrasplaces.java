package Strings.sentences;

public class removeextrasplaces {
    public static void main(String[] args){
        String s = " I   love   Java ";
s = s.trim().replaceAll("\\s+", " ");
System.out.println(s);
    }
}