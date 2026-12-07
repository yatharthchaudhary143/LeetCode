class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n=prices.length;

        int[][] dp=new int[n][2];
        for (int i=0; i<n; i++){
            Arrays.fill(dp[i],-1);
        }

        return helper(0, 1, fee, prices, dp);
    }

    private int helper(int i, int buy, int fee, int[] prices, int[][] dp){
        if (i==prices.length) return 0;

        if (dp[i][buy]!=-1) return dp[i][buy];

        int profit=0;

        if (buy==1){
            int take=-prices[i]+helper(i+1, 0, fee, prices, dp);
            int ntake=helper(i+1, 1, fee, prices, dp);
            profit=Math.max(take,ntake);
        }
        else {
            int sell=prices[i]-fee+helper(i+1, 1, fee, prices, dp);
            int nsell=helper(i+1, 0, fee, prices, dp);
            profit=Math.max(sell,nsell);
        }

        return dp[i][buy]=profit;
    }

}