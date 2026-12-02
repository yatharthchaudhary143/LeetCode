class Solution {
    public int countSquares(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;

        int[][] dp=new int[m][n];
        for (int i=0; i<m; i++){
            Arrays.fill(dp[i],-1);
        }

        int ans=0;
        for (int i=0; i<m; i++){
            for (int j=0; j<n; j++){
                ans+=helper(i, j, matrix, dp);
            }
        }

        return ans;
    }

    public int helper(int i, int j, int[][] mat, int[][] dp){
        if (i>=dp.length || j>=dp[0].length) return 0;

        if (mat[i][j]==0) return 0;

        if (dp[i][j]!=-1) return dp[i][j];

        int right=helper(i, j+1, mat, dp);
        int down=helper(i+1, j, mat, dp);
        int diag=helper(i+1, j+1, mat, dp);

        return dp[i][j]=1+Math.min(right, Math.min(down, diag));
    }
}