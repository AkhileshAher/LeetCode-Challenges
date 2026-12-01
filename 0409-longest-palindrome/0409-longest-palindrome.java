class Solution {
    public int longestPalindrome(String s) {
        int n = s.length();

        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        boolean isOdd = false;
        int res = 0;

        for(int freq : map.values()) {
            if(freq % 2 == 0) {
                res += freq;
            } else {
                isOdd = true;
                res += freq -1;
            }
        }
        return  isOdd ? res+1 : res;
    }
}