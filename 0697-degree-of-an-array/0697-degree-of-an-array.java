import java.util.*;
class Solution {
    public int findShortestSubArray(int[] nums) {
        HashMap<Integer , ArrayList<Integer>> map = new HashMap<>();
        int n= nums.length;


        for(int i=0;i<n;i++) {
            if(map.containsKey(nums[i])) {
                map.get(nums[i]).set(0, map.get(nums[i]).get(0)+1);
                map.get(nums[i]).set(2,i);
                
            }
             else {
            map.put(nums[i], new ArrayList<>(Arrays.asList(1, i, i)));
             }

        }
        int maxfreq=0;
        int minlength= Integer.MAX_VALUE;
       for(Map.Entry<Integer, ArrayList<Integer>> entry: map.entrySet()) {
        int freq= entry.getValue().get(0);
        int first_idx= entry.getValue().get(1);
        int last_idx = entry.getValue().get(2);
        
        int min = last_idx- first_idx +1;

        if(freq > maxfreq) {
            maxfreq=freq;
            minlength=min;
        }
        else if(freq==maxfreq) {
            minlength = Math.min(minlength , min);
        }



       }
       return minlength;
        
    }
}