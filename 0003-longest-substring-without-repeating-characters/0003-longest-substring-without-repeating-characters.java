class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        HashSet<Character> set=new HashSet<>();
        int low=0,high=0;
        int ans=0;
        while(high<n){
            while(set.contains(s.charAt(high))){
                set.remove(s.charAt(low));
                low++;
            }
            set.add(s.charAt(high));
            ans=Math.max(ans,high-low+1);
            high++;
        }
        return ans;
    }
}