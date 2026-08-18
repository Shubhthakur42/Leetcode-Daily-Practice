class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int[] Lg=new int[n];
        int[] Rg=new int[n];
        Lg[0]=height[0];
        Rg[n-1]=height[n-1];
        for(int i=1;i<n;i++){
            Lg[i]=Math.max(Lg[i-1],height[i]);
        }
        for(int i=n-2;i>=0;i--){
            Rg[i]=Math.max(height[i],Rg[i+1]);
        }
        int sum=0;
        for(int i=0;i<n;i++){
            int res=Math.min(Lg[i],Rg[i])-height[i];
            sum+=res;
        }
        return sum;
    }
}