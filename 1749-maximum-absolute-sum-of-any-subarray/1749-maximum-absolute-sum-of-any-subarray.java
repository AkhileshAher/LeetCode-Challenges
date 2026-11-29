class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int n = nums.length;
        int bestmax = nums[0];
        int bestmin = nums[0];
        int res = Math.abs(nums[0]);
        for(int i=1;i<n;i++) {
            int c1 = bestmax + nums[i];
            int c2 = bestmin + nums[i];
            int c3 = nums[i];
            bestmax = Math.max(c1,Math.max(c2,c3));
            bestmin = Math.min(c1,Math.min(c2,c3));
            res = Math.max(res,Math.max(Math.abs(bestmax),Math.abs(bestmin)));
        }
        return res;
    }
}