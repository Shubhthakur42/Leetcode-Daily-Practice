class Solution {
    public boolean isCheck(String word){
        int n=word.length();
        int i=0, j=n-1;
        while(i<=j){
            if(word.charAt(i)!=word.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    public boolean isPalindrome(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z') || (ch>='0' && ch<='9')){
                sb.append(ch);
            }
        }
        String word=sb.toString().toLowerCase();
        if(isCheck(word)) return true;
        return false;
    }
}