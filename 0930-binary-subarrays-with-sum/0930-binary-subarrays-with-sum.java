import java.util.*;
class Solution {
    public int numSubarraysWithSum(int[] arr, int k) {
        int n=arr.length;
  
  HashMap<Integer , Integer> map= new HashMap<>();
  int count=0;
        for(int i=1;i<n;i++) {
            arr[i]= arr[i-1]+ arr[i];
        }

        for(int i=0;i<n;i++) {
            if(arr[i]==k) {
                count ++;
            }

            int target = arr[i]-k;

            if(map.containsKey(target)) {
                int val= map.get(target);
                count+=val;
            }

            if(map.containsKey(arr[i])) {
                int val= map.get(arr[i]);
                map.put(arr[i], val+1);
            }
            else {
                map.put(arr[i],1);
            }

        }
        return count;
        
    }
}