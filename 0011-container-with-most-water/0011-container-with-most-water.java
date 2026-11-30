class Solution {
    public int maxArea(int[] height) {
        int n= height.length;

        // see j-i = width ,  and talikign about minimum hieght beteee two walls that no water will overfall , width*height = area , return total area . 

       int max_area=0;
       int i=0;
       int j=n-1;
       while(i<j) {
        int wi= j-i;
        int hi = Math.min(height[i], height[j]);

        int area= wi * hi;

        max_area= Math.max(max_area, area);


        if(height[i]<height[j]) {
            i++;
        }
        else {
            j--;
        }
       } 
       return max_area;
    }
}