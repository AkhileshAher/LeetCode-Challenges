class Solution {

    public static boolean isValid(int[] freq) {
        for(int cnt : freq) {
            if(cnt != 0) {
                return false;
            }
        }
        return true;
    }

    public boolean checkInclusion(String s1, String s2) {
        int k = s1.length();
        int m = s2.length();

        int[] freq = new int[26];

        if(k > m) {
            return false;
        }

        for(int i=0;i<k;i++) {
            freq[s1.charAt(i) - 'a']++;
        }

        for(int i=0;i<k;i++) {
            freq[s2.charAt(i) - 'a']--;
        }

        if(isValid(freq)) {
            return true;
        }

        for(int i=k;i<m;i++) {
            freq[s2.charAt(i - k) - 'a']++;
            freq[s2.charAt(i) - 'a']--;
            if(isValid(freq)) {
                return true;
            }
        }
        return false;
    }
}