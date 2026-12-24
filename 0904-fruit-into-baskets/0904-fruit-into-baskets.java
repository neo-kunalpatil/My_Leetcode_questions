import java.util.*;
class Solution {
    public int totalFruit(int[] arr) {
        int n=arr.length;
        int i=0;
        int j=0;
        HashMap<Integer , Integer> map= new HashMap<>();
        



int maxlen=0;
int len =0;
        while(j<n) {
              if(map.containsKey(arr[j])) {
            int val =  map.get(arr[j]);

            map.put(arr[j], val+1);
        }
        else {
            map.put(arr[j],1);
        }


        while(map.size()>2) {
            int val = map.get(arr[i]);
            if(val==1) {
                map.remove(arr[i]);
            }
            else {
                map.put(arr[i], val-1);
            }
            i++;
        }

        len = j-i+1;
        maxlen= Math.max(len , maxlen);
        j++;
        
            
           

        }

return maxlen;

        
    }
}