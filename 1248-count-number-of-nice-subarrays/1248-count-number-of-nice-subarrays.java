import java.util.*;
class Solution {
    public int numberOfSubarrays(int[] arr, int k) {
        int n= arr.length;
        int count = 0;
        int val=k;
int i=0;
int j=0;
   for(int x = 0; x < n; x++) {
            arr[x] = arr[x] % 2;
        }

        while(j<n) {
            if(arr[j]==1) {
                val--;
            }
            j++;

            while(val<0) {
               
                    if(arr[i]==1) {
                        val++;
                    }
                    i++;
                
            }

            if(val==0) {
                int temp=i;
                while(temp<j && arr[temp]==0) {
                    count++;
                    temp++;
                }
                count++;

                
            }
        }
       return count;
        
    }
}