class Solution {
    public int pivotIndex(int[] nums) {
        int n=nums.length;
        int total=0;
        for(int x:nums){
            total+=x;
        }
        int left=0,right=0;
        for(int i=0;i<n;i++){
            right=total-(nums[i]+left);
            if(left==right) return i;
            left+=nums[i];
        }
        return -1;
    }
}