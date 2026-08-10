class Solution {
    public boolean permutation(String str,String s1) {
        int[] freq=new int[26];
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            freq[ch-'a']++;
        }
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            freq[ch-'a']--;
        }
        for(int i=0;i<26;i++){
            if(freq[i]>0) return false;
        }
        return true;
    }
    public boolean checkInclusion(String s1, String s2) {
        StringBuilder sb=new StringBuilder(s2);
        int n1=s1.length();
        int n2=s2.length();
        if(n1>n2) return false;
        int low=0,high=0;
        while(high<n2) {
            while(high-low+1>n1) {
                low++;
            }
            if(high-low+1==n1){
                String str=sb.substring(low,high+1);
                if(permutation(str,s1)) return true;
            }
            high++;
        }
        return false;
    }
}