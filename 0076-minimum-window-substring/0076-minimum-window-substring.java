class Solution {
    public String minWindow(String s, String t) {
        int[] freq = new int[128];
        int n = s.length(), m = t.length();

        int low = 0, high = 0;
        int minLen = Integer.MAX_VALUE;
        int required = m;
        int start = 0;

        for (char ch : t.toCharArray()) {
            freq[ch]++;
        }

        while (high < n) {
            char ch = s.charAt(high);
            if (freq[ch] > 0) {
                required--;
            }

            freq[ch]--;

            while (required == 0) {

                if (high - low + 1 < minLen) {
                    minLen = high - low + 1;
                    start = low;
                }

                char left = s.charAt(low);
                freq[left]++;
                if (freq[left] > 0) {
                    required++;
                }

                low++;
            }

            high++;
        }
        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}