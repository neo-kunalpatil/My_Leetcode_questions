import java.util.*;
class Solution {
    public int waysToSplitArray(int[] nums) {
        int n=nums.length;
        long[] psum= new long[n];
        long[] ssum= new long[n];

        for(int i=0;i<n;i++) {
            if(i==0) {
                psum[i]=nums[i];
            }
            else{
                psum[i] = psum[i-1]+nums[i];
            }
        }

        for(int i=n-1;i>=0;i--) {
            if(i==n-1) {
                ssum[n-1]= nums[n-1];
            }
            else {
                ssum[i]= ssum[i+1]+nums[i];
            }
        }
int count=0;
        for(int i=0;i<n-1;i++) {
            
         if(psum[i]>= ssum[i+1]) {
                count++;
            
        }
        }
        
    return count;
    }
}