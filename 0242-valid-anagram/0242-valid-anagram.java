import java.util.*;
class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character , Integer> smap= new HashMap<>();
        HashMap<Character , Integer> tmap= new HashMap<>();
        if(s.length()!= t.length()) {
            return false;
        }

        for(int i=0;i<s.length();i++) {
            char ch= s.charAt(i);

            if(smap.containsKey(ch)) {
                int val = smap.get(ch);

                smap.put(ch , val+1);
            }
            else {
                smap.put(ch,1);
            }


        }


        for(int i=0;i<t.length();i++) {
            char ch= t.charAt(i);

            if(tmap.containsKey(ch)) {
                int val = tmap.get(ch);

                tmap.put(ch , val+1);
            }
            else {
                tmap.put(ch,1);
            }

            
        }


        for(char key: smap.keySet()) {
            int val1=smap.get(key);
            if(!tmap.containsKey(key)) {
                return false;
            }
            int val2= tmap.get(key);

            

            if(val1!=val2) {
                return false;
            }
        }

        return true;

        
    }
}