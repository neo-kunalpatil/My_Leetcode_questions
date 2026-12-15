import java.util.*;
class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int n= arr.length;
        int i=0;
        int j=i+k-1;
        double sum=0;
        double avg=0;
        double max = Integer.MIN_VALUE;

        for(int a=0;a<=k-1;a++) {
            sum+=arr[a];
        }
         avg= sum/k;
            max= Math.max(max, avg);
        i++;
        j++;

        while(j<n) {
           sum= sum-arr[i-1]+arr[j];
            avg= (double)sum/k;
            max= Math.max(max, avg);

            i++;
            j++;
        }


        return max;
    }
}