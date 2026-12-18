import java.util.*;
class Solution {
    public int longestOnes(int[] arr, int k) {
        int n= arr.length;
        int i=0;
        int j=0;
        int maxlen=0;
        int val=k;

        while(j<n) {
            if(arr[j]==0) {
                val--;
            }

            while(val<0) {
                if(arr[i]==0) {
                    val++;
                }
                i++;
            }

            int len =j-i+1;
            maxlen = Math.max(maxlen , len);
            j++;

        }
            return maxlen;
            

        
    }
}