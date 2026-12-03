class Solution {

    private static boolean possible(int[] bloomDays,int day, int m, int k) {
        int n = bloomDays.length;
        int cnt = 0;
        int totalbouqs = 0;
        for(int i=0;i<n;i++) {
            if(bloomDays[i] <= day) {
                cnt++;
            } else {
                totalbouqs += cnt/k;
                cnt = 0;
            }
        }
        totalbouqs += cnt/k;
        return totalbouqs >= m;
    }

    public int minDays(int[] bloomDay, int m, int k) {

        int n = bloomDay.length;
        if(m * k > n) return -1;

        int low = 0;
        int high = 0;

        for(int day : bloomDay) {
            low = Math.min(low,day);
            high = Math.max(high,day);
        }
        int ans = -1;
        while(low <= high) {
            int mid = low + (high - low)/2;
            if(possible(bloomDay,mid,m,k)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }
}