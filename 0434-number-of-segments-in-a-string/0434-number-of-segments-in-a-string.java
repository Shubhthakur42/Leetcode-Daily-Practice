class Solution {
    public int countSegments(String s) {
        s=s.trim();
        if(s.length()==0) return 0;
        int n=s.length();
        String[] arr=s.split("\\s+");
        return arr.length;
    }
}