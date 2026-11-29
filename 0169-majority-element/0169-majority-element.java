import java.util.Arrays;
class Solution {
    public int majorityElement(int[] nums) {
        int candidate=0;
        int count=0;
        int n =nums.length;

for(int i=0;i<n;i++) {
        if(count ==0) {
            candidate= nums[i];
        }

        if(nums[i]==candidate) {
            count++;
        }
        else{
            count--;
        }
        
       


    }
    return candidate;
    }
}
















//  int n= nums.length;
//         int occur = n/2;
//         int count=1;
//         Arrays.sort(nums);

//         int i=0;
//         for(int j=1;j<n;j++) {
//             if(nums[j]==nums[j-1]) {
//                 count ++;
//             }
            
//             else {
//                  count=1;
                
//                 }
//                  if(count>occur) {
//                     return nums[j];
//                 }

               

            
//         }
        
// return nums[0];