class Solution {
    public long gridGame(int[][] grid) {
        int n = grid[0].length;
        long[] prefixTop = new long[n];
        long[] prefixBottom = new long[n];

        prefixTop[0] = grid[0][0];
        prefixBottom[0] = grid[1][0];
        for (int i = 1; i < n; i++) {
            prefixTop[i] = prefixTop[i - 1] + grid[0][i];
            prefixBottom[i] = prefixBottom[i - 1] + grid[1][i];
        }

        long result = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            long topPoints = (i == n - 1) ? 0 : prefixTop[n - 1] - prefixTop[i];
            long bottomPoints = (i == 0) ? 0 : prefixBottom[i - 1];
            long secondRobotPoints = Math.max(topPoints, bottomPoints);
            result = Math.min(result, secondRobotPoints);
        }

        return result;
    }
}
