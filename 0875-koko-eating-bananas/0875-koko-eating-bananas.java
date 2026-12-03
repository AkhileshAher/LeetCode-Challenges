class Solution {

    private static long getK(int[] piles,int speed) {
        long cnt = 0;
        for(int i=0;i<piles.length;i++) {
            cnt += ((long)piles[i] + speed - 1) / speed;
        }
        return cnt;
    }

    public int minEatingSpeed(int[] piles, int h) {

        int low = 1;
        int high = 0;
        int ans = 1;

        for(int num : piles) {
            high = Math.max(high,num);
        }

        while(low <= high) {
            int mid = low + (high - low)/2;
            if(getK(piles,mid) <= h) {
                ans = mid;
                high = mid - 1;
            } else{
                low = mid + 1;
            }
        }
        return ans;
    }
}