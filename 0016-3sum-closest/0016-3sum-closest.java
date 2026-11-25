class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n = nums.length;
        int resSum = 0;
        int maxDiff = Integer.MAX_VALUE;
        int diff = 0;
        Arrays.sort(nums);
        for(int i=0;i<n-2;i++) {

            int lp = i+1;
            int rp = n-1;

            while(lp < rp) {
                int sum = nums[i] + nums[lp] + nums[rp];

                diff = Math.abs(sum-target);
                if(diff < maxDiff) {
                        maxDiff = diff;
                        resSum = sum;
                }

                if(sum == target) {
                    return sum;
                } else if (sum < target) {
                    lp++;
                } else {
                    rp--;
                }
            }
        }
        return resSum;
    }
}