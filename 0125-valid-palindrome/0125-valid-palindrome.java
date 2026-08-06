class Solution {
    public boolean palindrome(String sb) {
        int i=0;
        int j=sb.length()-1;
        while(i<j) {
            if(sb.charAt(i)!=sb.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    public boolean isPalindrome(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++) {
            char ch=s.charAt(i);
            if((ch >=65 && ch<91) || (ch>=97 && ch<123) || (ch >= 48 && ch <= 57)){
                sb.append(ch);
            }
        }
        String str=sb.toString().toLowerCase();
        System.out.println(str);
        return palindrome(str);
    }
}