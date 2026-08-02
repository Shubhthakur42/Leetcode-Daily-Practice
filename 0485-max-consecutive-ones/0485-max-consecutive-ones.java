class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int low=0,high=0;
        int count=0,maxCount=0;
        while(high<n) {
            if(nums[high]==1) count++;
            if(nums[high]==0) {
                while(nums[high]!=0) {
                    high++;
                }
                low=high;
                count=0;
            }
            maxCount=Math.max(count,maxCount);
            high++;
        }
        return maxCount;
    }
}