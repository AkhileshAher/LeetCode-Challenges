class Solution {
    public int maxProduct(int[] nums) {
        int maxend = nums[0];
        int minend = nums[0];
        int ans = nums[0];

        for(int i=1;i<nums.length;i++) {
            int c1 = maxend * nums[i];
            int c2 = minend * nums[i];
            int c3 = nums[i];
            minend = Math.min(c1,Math.min(c2,c3));
            maxend = Math.max(c1,Math.max(c2,c3));
            ans = Math.max(ans,Math.max(minend,maxend));
        }
        return ans;
    }
}