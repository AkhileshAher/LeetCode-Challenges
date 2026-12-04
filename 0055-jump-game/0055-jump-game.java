class Solution {
    public boolean canJump(int[] nums) {
        int maxJump = 0;
        int n = nums.length;
        for(int i=0;i<n;i++) {
            if(maxJump < i) {
                return false;
            }
            if(maxJump >= n) {
                return true;
            }
            maxJump = Math.max(maxJump, i + nums[i]);
        }

        return true;
    }
}