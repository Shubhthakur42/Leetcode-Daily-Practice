class Solution {
    public int maxArea(int[] height) {
        int n=height.length;
        int i=0,j=n-1;
        int maxArea=0;
        while(i<j) {
            int heig=Math.min(height[i],height[j]);
            int width=j-i;
            int area=heig*width;
            maxArea=Math.max(area,maxArea);
            if(height[i]>=height[j]) j--;
            else i++;
        }
        return maxArea;
    }
}