import java.util.*;
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> res= new ArrayList<>();
        int n= nums.length;

        Arrays.sort(nums);
    
        for(int i=0;i<n;i++) {
            for(int j=i+1;j<n;j++) {
                     int left= j+1;
                      int right=n-1;

                if(i>0 && nums[i]==nums[i-1]) {
                    continue;
                }

                if(j>i+1 && nums[j]==nums[j-1]) {
                    continue;
                }
             while(left<right) {
                long sum = nums[i]+ nums[j] ;
                sum += nums[left]+ nums[right];


                if(sum==target) {
                    res.add(Arrays.asList(nums[i], nums[j] ,nums[left], nums[right]));
                    left++;
                    right--;

                

                 while(left<right && nums[left]==nums[left-1]) {
                    left++;
                }

                while(left<right && nums[right]==nums[right+1]) {
                    right--;
                }
                }

                else if(sum<target) {
                    left++;
                }

                else {
                    right--;
                }
}


                



            }
        }

        return res;
        
    }
}