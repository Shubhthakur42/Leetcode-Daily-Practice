class Solution {
    public int longestOnes(int[] nums, int k) {
        int n=nums.length;
        int low=0,high=0;
        int noz=0;
        int res=0;
        while(high<n) {
            if(nums[high]==0) noz++;
            while(noz>k) {
                if(nums[low]==0) noz--;
                low++;
            }
            
            res=Math.max(res,high-low+1);
            high++;
        }
        return res;
    }
}