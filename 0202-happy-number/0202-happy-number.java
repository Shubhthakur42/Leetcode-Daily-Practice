class Solution {
    public int ishappy(int n){
        int sum=0;
        while(n!=0){
            int dig=n%10;
            sum+=dig*dig;
            n/=10;
        }
        return sum;
    }
    public boolean isHappy(int n) {
        if(n==1) return true;
        if(n==4) return false;
        int res=ishappy(n);
        return isHappy(res);
    }
}