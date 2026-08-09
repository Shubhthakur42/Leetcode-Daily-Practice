class Solution {
    public int maxi(int[] freq) {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<freq.length;i++){
            if(freq[i]>max) max=freq[i];
        }
        return max;
    }
    public int characterReplacement(String s, int k) {
        int[] freq=new int[26];
        int n=s.length();
        int high=0,low=0;
        int ans=0;
        while(high<n) {
            char ch=s.charAt(high);
            freq[ch-'A']++;
            int max=maxi(freq);
            int len=high-low+1;
            int diff=len-max;
            while(diff>k){
                char lowch=s.charAt(low);
                freq[lowch-'A']--;
                low++;
                max=maxi(freq);
                len=high-low+1;
                diff=len-max;
            }
            ans=Math.max(ans,high-low+1);
            high++;
        }
        return ans;
    }
}