class Solution {
    public boolean isAnagram(String s1, String s2){
        if(s1.length()!=s2.length()) return false;
        int[] freq=new int[26];
        for(int i=0;i<s1.length();i++){
            char ch=s1.charAt(i);
            freq[ch-'a']++;
        }
        for(int i=0;i<s2.length();i++){
            char ch=s2.charAt(i);
            freq[ch-'a']--;
        }
        for(int i=0;i<=25;i++){
            if(freq[i]!=0) return false;
        }
        return true;
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans=new ArrayList<>();
        int n=strs.length;
        HashSet<String> set=new HashSet<>();
        for(int i=0;i<n;i++){
            ArrayList<String> arr=new ArrayList<>();
            if(set.contains(strs[i])) continue; 
            for(int j=i;j<n;j++){
                boolean res=isAnagram(strs[i],strs[j]);
                if(res){
                    arr.add(strs[j]);
                    set.add(strs[j]);
                }
            }
            ans.add(new ArrayList<>(arr));
            arr.clear();
        }
        return ans;
    }
}