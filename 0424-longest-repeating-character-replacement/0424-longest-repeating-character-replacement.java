class Solution {

    public static int findMax(int[] freq) {
        int ans = 0;
        for(int i=0;i<freq.length;i++) {
            ans = Math.max(ans, freq[i]);
        }
        return ans;
    }

    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] freq = new int[256];
        int low = 0,high = 0;
        int res = Integer.MIN_VALUE;
        for(high = 0;high < n;high++) {
            freq[s.charAt(high)]++;

            int len = high-low+1;
            int majority = findMax(freq);
            int diff = len - majority;

            while(diff > k) {
                freq[s.charAt(low)]--;
                low++;
                majority = findMax(freq);
                len = high-low+1;
                diff = len - majority;
            }
            len = high-low+1;
            res = Math.max(res,len);
        }
        return res;
    }
}