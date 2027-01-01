import java.util.*;
class Solution {
    public int findPeakElement(int[] arr) {
        int n=arr.length;
        int l=0;
        int r=n-1;

        if(n==1) {
            return 0;
        }

    if(arr[0]>arr[1]) 
    {
        return 0;
    }


    if(arr[n-1]>arr[n-2]) {
        return n-1;
    }

while(l<r) {
            int mid= (l+r)/2;

            if(arr[mid] > arr[mid+1]) {
                r=mid;
            }
            else  {
                l=mid+1;
            }
        }
       
      return l;


    }
}












// if(n==1) {
//     return 0;
// }
//         for(int i=0;i<n;i++) {
// if(i==0) {
// if(arr[i]>arr[i+1]) {
//     return i;
// }
// }

// else if(i==n-1) {
// if(arr[i]>arr[i-1]) {
//     return i;
// }
// }
//     else if(arr[i]> arr[i-1] && arr[i]>arr[i+1]) {
//                 return i;
//             }
            
        
//         }        




// return -1;
