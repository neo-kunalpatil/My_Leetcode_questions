import java.util.HashSet;
class Solution {
   public int reverse(int ele) {
      int rev=0;
        while (ele > 0) {
        int rem = ele % 10;
        rev = rev * 10 + rem;
        ele = ele / 10;
    }

    return rev;
    }
    public int countDistinctIntegers(int[] nums) {
        HashSet<Integer> set= new HashSet<>();
       int n= nums.length;
       for(int i=0;i<n;i++) {
        set.add(nums[i]);
        set.add(reverse(nums[i]));
       }

       return set.size();

        
    }
}