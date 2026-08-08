class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int num: nums) {
            set.add(num);
        }
        int count=0;
        int maxCount=0;
        for(int num: set) {
            if(!set.contains(num-1)) {
                count=1;
                while(set.contains(num+1)){
                    count++;
                    num=num+1;
                }
                maxCount=Math.max(count,maxCount);
            }
        }
        return maxCount;
    }
}