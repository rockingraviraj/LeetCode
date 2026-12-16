class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int dp[][] = new int[n][n+1];

        for(int i = 0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }


        return Solve(-1,n-1,nums,dp);
        
    }
    private int Solve(int last ,int i , int[] nums,int[][] dp) {
        if(i < 0){
            return 0;
        }

        if(dp[i][last+1] != -1){
            return dp[i][last+1];
        }
        int pick = 0;
        int not = 0;
        if(last ==-1 || nums[last] > nums[i]){
            pick = 1 + Solve(i,i-1,nums,dp);
        }
        not = 0 + Solve(last,i-1,nums,dp);

        return dp[i][last+1] = Math.max(pick,not);
    }
}