import java.util.*;
class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> ans= new ArrayList<>();
        int n1= nums1.length;
        int n2=nums2.length;

        HashSet<Integer> n1set = new HashSet<>();
        HashSet<Integer> n2set= new HashSet<>();
        ans.add(new ArrayList<>()); // index 0
        ans.add(new ArrayList<>()); // index 1

        for(int i=0;i<n1;i++) {
        n1set.add(nums1[i]);
        }

        for(int i=0;i<n2;i++) {
            n2set.add(nums2[i]);
        }

        for(int ele:n1set) {
            if(!n2set.contains(ele)) {
                ans.get(0).add(ele);

            }
        }

           for(int ele: n2set) {
            if(!n1set.contains(ele)) {
                ans.get(1).add(ele);

            }
        }

    
        return ans;
        
    }
}