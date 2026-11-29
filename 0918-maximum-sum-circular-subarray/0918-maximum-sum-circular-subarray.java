class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        int currMax = 0, currMin = 0;
        int maxSum = nums[0], minSum = nums[0];
        int total = 0;

        for(int num : nums) {
            currMax = Math.max(currMax + num,num);
            maxSum = Math.max(maxSum, currMax);

            currMin = Math.min(currMin + num, num);
            minSum = Math.min(minSum,currMin);

            total += num;
        }

        if(maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, total - minSum);
    }
}