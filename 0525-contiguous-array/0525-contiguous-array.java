import java.util.*;
class Solution {
    public int findMaxLength(int[] arr) {
        int n=arr.length;
        int[] ans= new int[n];
        for(int i=0;i<n;i++) {
            if(arr[i]==0) {
                arr[i]=-1;
            }
            
        }

        for(int i=0;i<n;i++) {
            if(i==0) {
                ans[i]=arr[i];
            }
            else  {
                ans[i]= ans[i-1]+arr[i];
            }

        }
        HashMap<Integer , Integer> map= new HashMap<>();
        int maxlength=0;
        for(int i=0;i<n;i++) {
            // perform operations on ans
            map.put(0,-1);
            
            if(map.containsKey(ans[i])) {
                int val= map.get(ans[i]);
                int len= i-val;
               
                maxlength= Math.max(len, maxlength);
            }
            else {
                map.put(ans[i],i);

            }
        }
        return maxlength;
        
    }
}