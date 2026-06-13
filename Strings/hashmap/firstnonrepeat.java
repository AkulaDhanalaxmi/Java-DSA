package Strings.hashmap;

import java.util.HashMap;

public class firstnonrepeat {
    public static void main(String[] args){
        String a="abcabde";
        char[] s=a.toCharArray();
        HashMap<Character,Integer> map=new HashMap<>();
         for (char ch : a.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        for (char k: s){
            if(map.get(k)==1){
                System.out.println(k);
                break;
            }
        }
    }
    
}
