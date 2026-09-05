class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int[] lg=new int[n];
        int[] rg=new int[n];
        lg[0]=height[0];
        rg[n-1]=height[n-1];
        for(int i=1;i<n;i++){
            lg[i]=Math.max(lg[i-1],height[i]);
        }
        for(int i=n-2;i>=0;i--){
            rg[i]=Math.max(rg[i+1],height[i]);
        }
        int water=0;
        for(int i=0;i<n;i++){
            int w=Math.min(lg[i],rg[i])-height[i];
            water+=w;
        }
        return water;
    }
}