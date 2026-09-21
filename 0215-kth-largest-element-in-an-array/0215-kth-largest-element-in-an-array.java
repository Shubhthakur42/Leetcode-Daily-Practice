class Solution {
    public int findKthLargest(int[] nums, int k) {
        int n=nums.length;
        int i=0;
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        while(i<n){
            pq.add(nums[i]);
            if(pq.size()>k){
                pq.remove();
            }
            i++;
        }
        return pq.remove();
    }
}