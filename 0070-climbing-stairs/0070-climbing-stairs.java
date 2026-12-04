class Solution {

    private static int countWays(int[] dp,int n) {
        
        if(dp[n] != -1) {
            return dp[n];
        }

        int step1 = countWays(dp,n-1);
        int step2 = countWays(dp,n-2);
        dp[n] = step1 + step2;
        return dp[n];
    }

    public int climbStairs(int n) {
        int [] dp = new int[n+1];
        Arrays.fill(dp,-1);
        dp[0] = 1;
        dp[1] = 1;
        return countWays(dp,n);
    }
}