import java.util.*;
class Solution {
    public boolean checkSubarraySum(int[] arr, int k) {
        int n= arr.length;
        HashMap<Integer , Integer> map= new HashMap<>();
for(int i=1;i<n;i++) {
    arr[i]+=arr[i-1];
}
        map.put(0,-1);
        for(int i=0;i<n;i++) {
           
            int target = arr[i]%k;

            if(map.containsKey(target)) {
                if(i- map.get(target)>=2) {
                    return true;
                }
            }
            else {
                map.put(target, i);
               
                 }
        }
    

       return false; 
    }
}