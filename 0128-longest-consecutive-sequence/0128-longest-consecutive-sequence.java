class Solution {
    public int longestConsecutive(int[] nums) {
       int n=nums.length;
       HashSet<Integer> set=new HashSet<>();
       for(int x:nums){
            set.add(x);
       } 
       int count=0,maxCount=0;
       for(int i:set){
            if(!set.contains(i-1)){
                count=1;
                while(set.contains(i+1)){
                    count++;
                    i=i+1;    
                }
                maxCount=Math.max(count,maxCount);
            }
       }
       return maxCount;
    }
}