class Solution {
    public boolean judgeCircle(String moves) {
        int n=moves.length();
        int sum=0;
        for(int i=0;i<n;i++){
            if(moves.charAt(i)=='L') sum-=1;
            else if(moves.charAt(i)=='R') sum+=1;
            else if(moves.charAt(i)=='U') sum+=4;
            else if(moves.charAt(i)=='D') sum-=4;
        }
        if(sum==0) return true;
        return false;

    }
    
}