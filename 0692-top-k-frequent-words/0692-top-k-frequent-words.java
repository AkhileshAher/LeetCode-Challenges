class Solution {

    static class Pair implements Comparable<Pair> {
        String s;
        int freq;

        public Pair(String s, int freq) {
            this.s = s;
            this.freq = freq;
        }

        @Override
        public int compareTo(Pair p2) {
            if(this.freq != p2.freq) {
                return p2.freq - this.freq;
            }
            return this.s.compareTo(p2.s);
        }
    }

    public List<String> topKFrequent(String[] words, int k) {
        int n = words.length;
        
        Map<String, Integer> map = new HashMap<>();
        for(String s : words) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for(String s : map.keySet()) {
            pq.add(new Pair(s, map.get(s)));
        }
        List<String> ans = new ArrayList<>();
        for(int i=0;i<k;i++) {
            ans.add(pq.remove().s);
        }
        return ans;
    }
}