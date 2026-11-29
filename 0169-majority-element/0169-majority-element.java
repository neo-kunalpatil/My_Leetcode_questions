import java.util.Arrays;
class Solution {
    public int majorityElement(int[] nums) {
        
        int n= nums.length;
        int occur = n/2;
        int count=1;
        Arrays.sort(nums);

        int i=0;
        for(int j=1;j<n;j++) {
            if(nums[j]==nums[j-1]) {
                count ++;
            }
            else {
                 count=1;
                
                }

                if(count>occur) {
                    return nums[j];
                }

            
        }
        
return nums[0];


    }
}