import java.util.*;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        int n1= nums1.length;
        int n2=nums2.length;
       
        HashSet<Integer> n1set= new HashSet<>();

        HashSet<Integer> result =new HashSet<>();

        for(int ele: nums1) {
            n1set.add(ele);
        }

        for(int ele:nums2) {
            if(n1set.contains(ele)) {
                result.add(ele);
            }
        }

        int[] res= new int[result.size()];
        int i=0;
        for(int ele:result) {
            res[i++]=ele;
        }
       
       return res;
    }
   
}