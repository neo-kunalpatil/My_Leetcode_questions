class Solution {
    public int search(int[] arr, int target) {
        
int n=arr.length;
        int l=0;
        int h=n-1;
        

        while(l<=h) {
            int mid=(l+h)/2;

            if(target==arr[mid]) {
                 return mid;
            }
            else if(target>arr[mid]) {
                l= mid+1;
            }
            else if(target<arr[mid]) {
                h=mid-1;
            }
        }
        return -1;
    }
}