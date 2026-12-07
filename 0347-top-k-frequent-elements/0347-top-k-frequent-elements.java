class Solution {

    static class Pair implements Comparable<Pair> {
        int num;
        int freq;

        public Pair(int num, int freq) {
            this.num = num;
            this.freq = freq;
        }

        @Override
        public int compareTo(Pair p2) {
            return p2.freq - this.freq;
        }
    }

    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums) {
            map.put(num, map.getOrDefault(num,0) + 1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        
        for(int key : map.keySet()) {
            Pair p = new Pair(key,map.get(key));
            pq.add(p);
        }

        int[] ans = new int[k];
        for(int i=0;i<k;i++) {
            ans[i] = pq.remove().num;
        }
        return ans;

    }
}