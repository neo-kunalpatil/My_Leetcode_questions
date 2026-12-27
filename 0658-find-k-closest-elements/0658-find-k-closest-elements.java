import java.util.*;
class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> res=  new ArrayList<>();
        int n=arr.length;
        int i=0;
        int j=k-1;


while(j<n-1) {
    int left = Math.abs(arr[i]-x);
    int right = Math.abs(arr[j+1]-x);

    if(left<right || left==right && arr[i]< arr[j+1]) {
        break;
    }
    i++;
    j++;

}
for(int a=i;a<=j;a++) {
    res.add(arr[a]);
}

return res;

        
    }
}