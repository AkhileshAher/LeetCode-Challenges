class Solution {

    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int[] row : matrix) {
            for (int num : row) {
                pq.add(num);
            }
        }

        for (int i = 0; i < k - 1; i++) {
            pq.remove();
        }

        return pq.remove();
    }
}