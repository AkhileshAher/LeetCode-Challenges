class Solution {

    public static boolean isAnagram(int[] freq1,int[] freq2) {
        for(int i=0;i<26;i++) {
            if(freq1[i] != freq2[i]) {
                return false;
            }
        }
        return true;
    }

    public List<Integer> findAnagrams(String s, String p) {
        int n = s.length();
        int k = p.length();
        int[] freq1 = new int[26];
        int[] freq2 = new int[26];
        List<Integer> ans = new ArrayList<>();

        if (k > n) {
            return ans;
        }

        for(int i=0;i<k;i++) {
            freq1[p.charAt(i) - 'a']++;
            freq2[s.charAt(i) - 'a']++;
        }

        if(isAnagram(freq1,freq2)) {
            ans.add(0);
        }

        for(int i=k;i<n;i++) {
            freq2[s.charAt(i-k) - 'a']--;
            freq2[s.charAt(i) - 'a']++;
            if(isAnagram(freq1,freq2)) {
                ans.add(i-k+1);
            }
        }
        return ans;
    }
}