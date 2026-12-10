class NumArray {
int[] pse;
    public NumArray(int[] nums) {
        int n= nums.length;
        pse= new int[n];
        for(int i=0;i<n;i++) {
            if(i==0) {
                pse[0]= nums[0];
             
            }
            else {
            pse[i]= pse[i-1]+nums[i]; 
            }
        }
          
    }
    
    public int sumRange(int left, int right) {
          if(left == 0) {
            return pse[right];
        }

        return pse[right] - pse[left-1];
    
        
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */