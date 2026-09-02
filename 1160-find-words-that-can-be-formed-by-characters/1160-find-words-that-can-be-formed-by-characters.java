class Solution {
    public boolean isAnagram(String s1, String chars){
        int[] freq=new int[26];
        for(int i=0;i<chars.length();i++){
            freq[chars.charAt(i)-'a']++;
        }
        for(int i=0;i<s1.length();i++){
            freq[s1.charAt(i)-'a']--;
            if(freq[s1.charAt(i)-'a'] <0 ) return false;
        }
        return true;
    }
    public int countCharacters(String[] words, String chars) {
        int n=words.length;
        int sum=0;
        for(int i=0;i<n;i++){
            if(isAnagram(words[i],chars)) sum+=words[i].length();
        }
        return sum;
    }
}