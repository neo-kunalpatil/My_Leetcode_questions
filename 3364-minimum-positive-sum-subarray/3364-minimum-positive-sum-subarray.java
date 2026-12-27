import java.util.*;
class Solution {
    public int minimumSumSubarray(List<Integer> arr, int l, int r) {
        int n=arr.size();
        int i=0;
        int j=0;
        int minsum = Integer.MAX_VALUE;
        int sum=0;
      


while(i<n) {
    j=i;
    sum=0;
        while(j<n  && j-i+1<=r) {
            int len=j-i+1;
            sum+=arr.get(j);

            if(len>=l && len<=r && sum>0) {
                minsum= Math.min(minsum, sum);
            }
            j++;

            
        }
        i++;
}
if(minsum== Integer.MAX_VALUE) {
    return -1;
}

return minsum;
    }
}