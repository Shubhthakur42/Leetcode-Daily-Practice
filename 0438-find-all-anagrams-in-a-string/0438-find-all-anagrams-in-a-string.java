class Solution {
    public boolean isAnagram(StringBuilder sb,String p) {
        char[] freq=new char[26];
        for(int i=0;i<=sb.length()-1;i++) {
            char ch=sb.charAt(i);
            freq[ch-97]++;
        }
        for(int i=0;i<p.length();i++) {
            char ch=p.charAt(i);
            freq[ch-97]--;
        }
        for(int i=0;i<=25;i++) {
            if(freq[i]!=0) return false;
        }
        return true;
    }
    public List<Integer> findAnagrams(String s, String p) {
        int n=s.length();
        int low=0,high=0;
        int k=p.length();
        StringBuilder sb=new StringBuilder("");
        List<Integer> ans=new ArrayList<>();
        while(high<n) {
            sb.append(s.charAt(high));
            if(high-low+1>k) {
                sb.deleteCharAt(0);
                low++;
            }
            if(high-low+1==k){
                boolean res=isAnagram(sb,p);
                if(res) ans.add(low);
            }
            high++;
        }
        return ans;
    }
}