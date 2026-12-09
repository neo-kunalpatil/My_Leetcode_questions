import java.util.*;
class Solution {
    public boolean checkIfExist(int[] arr) {
        int n= arr.length;
        HashSet<Integer> set= new HashSet<>();

  int zcount=0;      
  for(int i=0;i<n;i++) {
    set.add(arr[i]);

    if(arr[i]==0) {
    zcount++;
    }

  }

if(zcount>=2) {
    return true;
}


  for(int i:set) {
    if(i!=0) {
         int ele = 2*i;
       
         if(set.contains(ele)) {
            return true;
         }
       


        }
  }
        return false;
        
    }
}