class Solution {
    public int calc(Character ch){
        if(ch=='I') return 1;
        else if(ch=='V') return 5;
        else if(ch=='X') return 10;
        else if(ch=='L') return 50;
        else if(ch=='C') return 100;
        else if(ch=='D') return 500;
        else if(ch=='M') return 1000;
        else return 0;
    }
    public int romanToInt(String s) {
        int n=s.length();
        int res=0;
        int i;
        for(i=0;i<n-1;i++){
            int v1=calc(s.charAt(i));
            int v2=calc(s.charAt(i+1));
            if(v2<=v1) res+=v1;
            else res-=v1;
        }
        res+=calc(s.charAt(i));
        return res;
    }
}