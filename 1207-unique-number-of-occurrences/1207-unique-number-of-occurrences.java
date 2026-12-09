import java.util.*;
class Solution {

    public boolean uniqueOccurrences(int[] arr) {
        TreeMap<Integer, Integer> map= new TreeMap<>();
       

        for(int i=0;i<arr.length;i++) {
          if(map.containsKey(arr[i])) {
        
          map.put(arr[i], map.get(arr[i])+1);
          }
          else {
            map.put(arr[i],1);
          }
        }

    TreeSet<Integer> set= new TreeSet<>();

    for(int val: map.values()) {
        if(!set.add(val)) {
            return false;
        }
    }
        return true;
    }
}