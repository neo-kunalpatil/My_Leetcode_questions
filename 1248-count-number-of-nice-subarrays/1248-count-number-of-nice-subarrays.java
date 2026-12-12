import java.util.*;
class Solution {
    public int numberOfSubarrays(int[] arr, int k) {
        int n= arr.length;
   for(int i = 0; i < n; i++) {
            arr[i] = arr[i] % 2;
        }
        for(int i=1;i<n;i++) {
            arr[i]+=arr[i-1];
        }
        int count=0;
        HashMap<Integer , Integer> map= new HashMap<>();
       map.put(0, 1);

        for(int i=0;i<n;i++) {
            int target= arr[i]-k;
            if(map.containsKey(target)) {
                int val=map.get(target);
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