class Solution {
    public boolean isAllCapital(String word){
        int n=word.length();
        for(int i=0;i<n;i++){
            char ch=word.charAt(i);
            if(ch < 'A' || ch > 'Z')  return false;
        }
        return true;
    }
    public boolean isAllSmall(String word){
        int n=word.length();
        for(int i=0;i<n;i++){
            char ch=word.charAt(i);
            if(ch < 'a' || ch > 'z')  return false;
        }
        return true;
    }
    public boolean isFirstCapital(String word){
        int n=word.length();
        char c=word.charAt(0);
        if(c < 'A' || c > 'Z')  return false;
        for(int i=1;i<n;i++){
            char ch=word.charAt(i);
            if(ch < 'a' || ch > 'z')  return false;
        }
        return true;
    }
    public boolean detectCapitalUse(String word) {
        return isAllCapital(word) || isAllSmall(word) || isFirstCapital(word);
    }
}