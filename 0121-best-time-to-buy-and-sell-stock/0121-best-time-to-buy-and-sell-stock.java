class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int max=Integer.MIN_VALUE;
        int ans=Integer.MIN_VALUE;
        for(int i=n-1;i>=0;i--){
            max=Math.max(prices[i],max);
            int diff=max-prices[i];
            ans=Math.max(ans,diff);
        }
        return ans;
    }
}