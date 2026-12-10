import java.util.*;
class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        int[] leftarr= new int[n];
        int[] rightarr= new int[n];

        for(int i=1;i<n;i++) {
            leftarr[i]= leftarr[i-1]+nums[i-1];
        }

        for(int i=n-2;i>=0;i--) {
            rightarr[i]= rightarr[i+1] + nums[i+1];
        }


        for(int i=0;i<n;i++) {
            if(leftarr[i]==rightarr[i]) {
                return i;
            }
        }
        return -1;
        
    }
}