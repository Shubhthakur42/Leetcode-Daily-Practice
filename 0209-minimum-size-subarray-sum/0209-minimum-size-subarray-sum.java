class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int n=nums.length;
       int low=0,high=0;
       int sum=0,ans=Integer.MAX_VALUE;;
       while(high<n){
        sum+=nums[high];
        while(sum>=target){
            ans=Math.min(ans,high-low+1);
            sum-=nums[low];
            low++;
        }
        high++;
       } 
       if(ans==Integer.MAX_VALUE) return 0;
       return ans;
    }
}