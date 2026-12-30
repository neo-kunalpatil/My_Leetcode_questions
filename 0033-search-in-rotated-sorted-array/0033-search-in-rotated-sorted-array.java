import java.util.*;

class Solution {
    public int sort(int l , int r, int target, int[] arr) {
      

        while(l<=r) {
            int mid=(l+r)/2;
            if(arr[mid]==target) {
                return mid;
            }
            else if(arr[mid]>target) {
                r=mid-1;
            }
            else if(arr[mid]<target) {
                l=mid+1;
            }
            
        }
        return -1;
    }
    public int search(int[] nums, int target) {
       int n=nums.length;
       int l=0;
       int r=n-1; 
       while(l<r) {
         int mid = (l + r) / 2;

            if (nums[mid] > nums[r]) {
                l = mid + 1;
            }
            else {
                r = mid;
            }
        }

        int ind = l;

       
        int m = sort(0, ind- 1, target, nums);
        int k = sort(ind, n - 1, target, nums);

        if (m == -1 && k == -1) {
            return -1;
        }
        else if (m == -1) {
            return k;
        }
        else {
            return m;
        }
    }
}