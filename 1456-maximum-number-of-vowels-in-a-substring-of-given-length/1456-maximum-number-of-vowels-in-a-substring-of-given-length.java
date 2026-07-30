class Solution {
    public boolean isVowel(char ch) {
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') return true;
        return false;
    }
    public int maxVowels(String s, int k) {
        int n=s.length();
        int low=0,high=0;
        int count=0,maxCount=0;
        while(high<n) {
            if(isVowel(s.charAt(high))) count++;
            if(high-low+1>k){
                if(isVowel(s.charAt(low))) count--;
                low++;
            }
            if(high-low+1==k) maxCount=Math.max(count,maxCount);
            high++;
        }
        return maxCount;
    }
}