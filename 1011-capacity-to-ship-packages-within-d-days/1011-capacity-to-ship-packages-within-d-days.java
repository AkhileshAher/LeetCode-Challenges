class Solution {

    private static boolean isCapacity(int[] weights, int capacity,int days) {
        int totaldays = 1;
        int sum = 0;

        for (int weigh : weights) {
            if (sum + weigh <= capacity) {
                sum += weigh;
            } else {
                totaldays++;
                sum = weigh;
            }
        }
        return totaldays <= days;
    }

    public int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;

        for(int weight : weights) {
            low = Math.max(low,weight);
            high += weight;
        }

        int ans = 0;

        while(low <= high) {
            int mid = low + (high - low)/2;
            if(isCapacity(weights,mid,days)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
}