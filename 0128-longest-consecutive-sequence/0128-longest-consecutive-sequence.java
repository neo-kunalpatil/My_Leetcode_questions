import java.util.*;
class Solution {
    public int longestConsecutive(int[] nums) {

    HashSet<Integer> set = new HashSet<>();
int n= nums.length;


for(int i=0;i<n;i++) {
    set.add(nums[i]);
}

int longest=0;
for(int num: set) {
     int current = num;
        int count=1; 
      
    if(!set.contains(num-1)) {
       
       
      while(set.contains(current + 1)) {
            count ++;
            current = current+1;
        }
        longest = Math.max(longest , count);

     }
     
}

return longest;
        
    }
}