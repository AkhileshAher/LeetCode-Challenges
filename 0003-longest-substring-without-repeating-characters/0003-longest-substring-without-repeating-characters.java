class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int low = 0, high = 0;
        int res = Integer.MIN_VALUE;

        Map<Character, Integer> map = new HashMap<>();
        while(high < n) {
            char ch = s.charAt(high);
            map.put(ch,map.getOrDefault(ch,0)+1);

            while(map.size() < (high-low+1)) {
                char fch = s.charAt(low);
                map.put(fch, map.get(fch)-1);
                if(map.get(fch) == 0) {
                    map.remove(fch);
                }
                low++;
            }
            res = Math.max(res,high-low+1);
            high++;
        }
        return res != Integer.MIN_VALUE ? res : 0;

    }
}