import java.util.*;
class Solution {
    public int findMiddleIndex(int[] nums) {
        int n=nums.length;
        int[] psum= new int[n];
        int[] ssum= new int[n];

        for(int i=1;i<n;i++) {
            psum[i]= psum[i-1]+nums[i-1];
        }


        for(int i=n-2;i>=0;i--) {
            ssum[i]= ssum[i+1]+nums[i+1];
        }

        for(int i=0;i<n;i++) {
            if(psum[i]==ssum[i]) {
                return i;
            }
        }
return -1;
        
    }
}