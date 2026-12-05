class Solution {
    public int maxProfit(int k, int[] prices) {
        int n=prices.length;

        int[][][] dp=new int[n][2][k+1];
        for (int i=0; i<n; i++){
            for (int j=0; j<2; j++){
                Arrays.fill(dp[i][j],-1);
            }
        }

        return helper(0, 1, k, prices, dp);
    }

    private int helper(int i, int buy, int cap, int[] prices, int[][][] dp){
        if (i==prices.length || cap==0) return 0;

        if (dp[i][buy][cap]!=-1) return dp[i][buy][cap];

        int profit=0;

        if (buy==1){
            int take=-prices[i]+helper(i+1, 0, cap, prices, dp);
            int ntake=helper(i+1, 1, cap, prices, dp);
            profit=Math.max(take,ntake);
        }
        else {
            int sell=prices[i]+helper(i+1, 1, cap-1, prices, dp);
            int nsell=helper(i+1, 0, cap, prices, dp);
            profit=Math.max(sell,nsell);
        }

        return dp[i][buy][cap]=profit;
    }

}