class Solution {
    public boolean permutation(StringBuilder sb, String s1) {
        int n=s1.length();
        int len=sb.length();
        if(n!=len) return false;
        int[] freq=new int[26];
        for(int i=0;i<n;i++) {
            char ch=s1.charAt(i);
            freq[ch-97]++;
        }
        for(int i=0;i<n;i++){
            char ch=sb.charAt(i);
            freq[ch-97]--;
        }
        for(int i=0;i<=25;i++){
            if(freq[i]!=0) return false;
        }
        return true;
    }
    public boolean checkInclusion(String s1, String s2) {
        int n1=s1.length();
        int n2=s2.length();
        int low=0,high=0;
        StringBuilder sb=new StringBuilder();
        while(high<n2) {
            sb.append(s2.charAt(high));
            if(high-low+1>n1){
                sb.deleteCharAt(0);
                low++;
            }
            if(high-low+1==n1) {
                if(permutation(sb,s1)) return true;
            }
            
            high++;
        }
        return false;
    }
}