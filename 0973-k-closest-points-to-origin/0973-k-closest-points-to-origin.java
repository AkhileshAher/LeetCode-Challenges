class Solution {

    static class Pair implements Comparable<Pair> {
        int[] pair;
        int dist;

        Pair(int[] pair, int dist) {
            this.pair = pair;
            this.dist = dist;
        }

        @Override
        public int compareTo(Pair p2) {
            return Integer.compare(this.dist, p2.dist);
        }
    }

    public int[][] kClosest(int[][] points, int k) {

        PriorityQueue<Pair> pq = new PriorityQueue<>();
        for (int[] row : points) {
            int dist = row[0] * row[0] + row[1] * row[1];
            pq.add(new Pair(row, dist));
        }

        int[][] ans = new int[k][2];
        for (int i = 0; i < k; i++) {
            Pair p = pq.remove();
            ans[i][0] = p.pair[0];
            ans[i][1] = p.pair[1];
        }
        return ans;
    }
}