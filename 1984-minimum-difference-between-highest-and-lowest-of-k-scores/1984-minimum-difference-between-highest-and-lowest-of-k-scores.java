import java.util.*;
class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);

        int i=0;
        int j=k-1;
        int dis=0;
        int mindis=Integer.MAX_VALUE;
        int n=nums.length;

        if(n==1) {
            return 0;
        }


        while(j<n) {
            dis= nums[j]- nums[i];
            mindis = Math.min(mindis , dis);
            i++;
            j++;
        }
return mindis;
        
    }
}