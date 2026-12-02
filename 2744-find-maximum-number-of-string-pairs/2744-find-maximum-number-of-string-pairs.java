import java.util.*;
class Solution {
    
    public String reverse(String s) {
        StringBuilder sb= new StringBuilder(s);
      sb.reverse();


      return sb.toString();

    }
    
    public int maximumNumberOfStringPairs(String[] words) {
        int n= words.length;
        HashSet<String> set= new HashSet<>();
int count=0;
        for(int i=0;i<n;i++) {
            String rev = reverse(words[i]);


            if(set.contains(rev)) {
                count++;
            }
            else {
                set.add(words[i]);
            }
        }
        return count;
        
    }
}