import java.util.*;
class Solution {
    public boolean containsNearbyDuplicate(int[] arr, int k) {
        int i=0;
        int j=0;
        int n=arr.length;
        

        HashSet<Integer> set = new HashSet<>();
       


        while(j<n) {
            if(set.contains(arr[j])) {
                return true;
            }
            else {
                set.add(arr[j]);
                
            }

            if((j-i)>=k) {
                set.remove(arr[i]);
                i++;
            }
            j++;
        }
return false;
        
    }
}