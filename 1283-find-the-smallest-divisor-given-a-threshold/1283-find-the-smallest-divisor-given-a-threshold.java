class Solution {

    private static boolean isPossible(int[] nums,int divisor, int threshold) {
        int sum = 0;
        for(int num : nums) {
            sum += Math.ceil((double) num/divisor);
        }
        return sum <= threshold;
    }

    public int smallestDivisor(int[] nums, int threshold) {

        int low = 0;
        int high = 0;
        
        for(int num : nums) {
            high = Math.max(high, num);
        }

        int divisor = 0;
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(isPossible(nums,mid,threshold)) {
                divisor = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return divisor;
    }
}