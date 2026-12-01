class Solution {
    public int maxNumberOfBalloons(String text) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : text.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        
        int count = Integer.MAX_VALUE;
        String str = "balloon";

        for(char ch : str.toCharArray()) {

            int freq = map.getOrDefault(ch,0);

            if(ch == 'l' || ch == 'o'){
                freq /= 2;
            }
            count = Math.min(count, freq);
        }
        return count;
    }
}