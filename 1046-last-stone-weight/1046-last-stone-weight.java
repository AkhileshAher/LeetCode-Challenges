class Solution {
    public int lastStoneWeight(int[] stones) {
        int n = stones.length;

        if(n == 1) return stones[0];

        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for(int i=0;i<n;i++) {
            pq.add(stones[i]);
        }

        while(pq.size() > 1) {
            int y = pq.remove();
            int x = pq.remove();
            if(x == y) {
                continue;
            } else if(x < y) {
                pq.add(y-x);
            }
        }
        if(pq.isEmpty()) return 0;
        return pq.remove();
    }
}