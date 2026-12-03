import java.util.Arrays;
class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;

        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i=0;i<n;i++) {
            if(map.containsKey(nums[i])) {
                int val =  map.get(nums[i]);

                map.put(nums[i], val+1);
            }
            else {
                map.put(nums[i],1);
            }

        }

        for(Integer key: map.keySet()) {
            if(map.get(key)> n/2) {
                return key;
            }
        }
        
    return -1;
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








//     int candidate=0;
//         int count=0;
//         int n =nums.length;

// for(int i=0;i<n;i++) {
//         if(count ==0) {
//             candidate= nums[i];
//         }

//         if(nums[i]==candidate) {
//             count++;
//         }
//         else{
//             count--;
//         }
        
       


//     }
//     return candidate;