import java.util.*;
class Solution {
    public int[] maxSlidingWindow(int[] arr, int k) {
        int n=arr.length;
        int i=0;
        int j=0;
        int index=0;
        int[] ans = new int[n-k+1];
        Deque<Integer> deq = new ArrayDeque<>();

        while(j<n) { 
 if(!deq.isEmpty() && deq.peekFirst()<i) {
                deq.pollFirst();
            }

             while(!deq.isEmpty() && arr[deq.peekLast()]<=arr[j]) {
                deq.pollLast();
            }

            deq.offerLast(j);

           
           

            if(j-i+1==k) {
                ans[index]= arr[deq.peekFirst()];
                index++;
                i++;
            }
            j++;
        
        
        
        
        
        
        }
        return ans;
    }
}