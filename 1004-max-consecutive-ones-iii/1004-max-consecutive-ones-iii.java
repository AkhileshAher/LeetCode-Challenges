class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int zcnt = 0;
        int maxLen = Integer.MIN_VALUE;
        int low = 0, high = 0;

        while(high < n) {
            if(nums[high] == 0) {
                zcnt++;
            }

            while(zcnt > k) {
                if(nums[low] == 0) {
                    zcnt--;
                }
                low++;
            }
            maxLen = Math.max(maxLen, high-low+1);
            high++;
        }
        return maxLen;
    }
}