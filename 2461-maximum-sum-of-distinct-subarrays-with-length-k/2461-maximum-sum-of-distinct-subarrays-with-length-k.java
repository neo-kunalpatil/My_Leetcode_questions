import java.util.*;
class Solution {
    public long maximumSubarraySum(int[] arr, int k) {
        int n=arr.length;
        int i=0;
        int j= i+k-1;
        long sum=0;
        long max= 0;
        HashMap<Integer, Integer> map= new HashMap<>();

for(int a=0;a<=k-1;a++) {
    if(map.containsKey(arr[a])) {
        int val= map.get(arr[a]);
        map.put(arr[a], val+1);
    }
    else {
        map.put(arr[a],1);
    }
    sum+=arr[a];
}

if(map.size()==k) {
    max=Math.max(max,sum);
}

i++;
j++;

while(j<n) {
    map.put(arr[i-1], map.get(arr[i-1])-1);
    if(map.get(arr[i-1])==0) {
        map.remove(arr[i-1]);
    }

    if(map.containsKey(arr[j])) {
        int val= map.get(arr[j]);
        map.put(arr[j], val+1);
    }
    else {
        map.put(arr[j],1);
    }

    sum= sum-arr[i-1]+arr[j];
    if(map.size()==k) {
        max= Math.max(max,sum);
    }
    i++;
    j++;
}


     
return max;
        
    }
}