class Solution {

    private static int fibbo(int[] dp,int n) {

        if(dp[n] != -1) {
            return dp[n];
        }

        dp[n] = fibbo(dp,n-1) + fibbo(dp,n-2);
        return dp[n];
    }

    public int fib(int n) {
        int[] dp = new int[n+1];
        if(n == 0 || n == 1) {
            return n;
        }
        Arrays.fill(dp,-1);
        dp[0] = 0;
        dp[1] = 1;
        return fibbo(dp,n);
    }
}