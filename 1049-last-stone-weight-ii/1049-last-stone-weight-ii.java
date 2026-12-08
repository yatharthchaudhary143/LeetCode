class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n=stones.length;

        int total=0;
        for (int x:stones){
            total+=x;
        }

        int[][] dp=new int[n][total/2+1];
        for (int i=0; i<n; i++){
            Arrays.fill(dp[i],-1);
        }

        int subsetSum=helper(n-1, total/2, stones, dp);

        return total-2*subsetSum;
    }

    private int helper(int i, int target, int[] nums, int[][] dp){
        if (target==0 || i<0) return 0;

        if (dp[i][target]!=-1) return dp[i][target];

        int npick=helper(i-1, target, nums, dp);
        int pick=0;
        if (nums[i]<=target){
            pick=nums[i]+helper(i-1, target-nums[i], nums, dp);
        }

        return dp[i][target]=Math.max(pick, npick);

    }
}