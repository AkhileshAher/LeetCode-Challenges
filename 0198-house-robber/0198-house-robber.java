class Solution {

    public static int robUtil(int[] dp, int[] nums, int idx) {
        if (idx >= nums.length) return 0;
        if(dp[idx] != -1) return dp[idx];

        int rob = nums[idx] + robUtil(dp, nums, idx + 2);
        int skip = robUtil(dp, nums, idx + 1);
        dp[idx] = Math.max(rob, skip);
        return dp[idx];
    }

    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return robUtil(dp, nums, 0);
    }
}