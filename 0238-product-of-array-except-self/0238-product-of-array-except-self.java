class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] parr = new int[n];
        int[] sarr= new int[n];
        int[] answer=new int[n];

        for(int i=0;i<n;i++) {
            if(i==0) {
                parr[i]=1;
            }
            else {
            parr[i]= parr[i-1] * nums[i-1];
            }
        }

        for(int i=n-1;i>=0;i--) {
            if(i==n-1) {
                sarr[i]=1;
            }
            else {
                sarr[i] = sarr[i+1]*nums[i+1];
            }
        }

        for(int i=0;i<n;i++) {
            answer[i]= parr[i]*sarr[i];
        }

        return answer;
        
    }
}