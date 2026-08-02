class Solution {
    public int maximum(int[] freq) {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<freq.length;i++) {
            if(freq[i]>max) max=freq[i];
        }
        return max;
    }
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int low=0,high=0;
        int res=0;
        int[] freq=new int[26];
        while(high<n) {
            char ch=s.charAt(high);
            freq[ch-65]++;
            int maxi=maximum(freq);
            int len=high-low+1;
            int diff=len-maxi;
            while(diff>k) {
                char c=s.charAt(low);
                freq[c-65]--;
                low++;
                maxi=maximum(freq);
                len=high-low+1;
                diff=len-maxi;
            }
            res=Math.max(res,high-low+1);
            high++;
        }
        return res;
    }
}