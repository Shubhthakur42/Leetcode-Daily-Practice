class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n=nums.length;
        HashSet<Integer> set=new HashSet<>();
        int low=0,high=0;
        while(high<n){
            
            
            
            if(Math.abs(low-high)>k){
                set.remove(nums[low]);
                low++;
            }
            if(set.contains(nums[high])){
                return true;
            }
            set.add(nums[high]);
            high++;
        }
        return false;
    }
}