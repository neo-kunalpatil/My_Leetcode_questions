class Solution {
    public int maxSatisfied(int[] arr, int[] grumpy, int k) {
int n=arr.length;
int i=0;
int j=k-1;
int maxsum=0;
int unsatsum=0;
for(int x=i;x<=j;x++) {
    if(grumpy[x]==1) {
        unsatsum+=arr[x];
    }
}
maxsum=unsatsum;

    while(j<n-1) {
        if(grumpy[i]==1) {
        unsatsum-=arr[i];
        }
        i++;
        j++;

        if(grumpy[j]==1) {
        unsatsum+=arr[j];
        }

        maxsum= Math.max(maxsum , unsatsum);
        
    }
   
int mainsum=0;
    for(int v=0;v<n;v++) {
        if(grumpy[v]==0) {
            mainsum+=arr[v];

        }
    }
   

 return mainsum + maxsum;
        
    }
}