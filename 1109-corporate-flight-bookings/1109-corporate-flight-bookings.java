import java.util.*;
class Solution {
    public int[] corpFlightBookings(int[][] arr, int num) {
        int n= arr.length;
       

        int[] ans= new int[num];

        for(int i=0;i<n;i++) {
            int first = arr[i][0];
            int last=arr[i][1];
            int seats= arr[i][2];

            ans[first-1]+=seats;
            if(last!=num) {
            ans[last]-=seats;
            }

        }
        for(int i=1;i<num;i++) {
            
            ans[i]= ans[i]+ans[i-1];

        }

            return ans;
    }
}