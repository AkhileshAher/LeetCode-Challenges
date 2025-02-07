import java.util.*;

class Solution 
{
    public int[] queryResults(int limit, int[][] queries) 
    {
        HashMap<Integer, Integer> ballMap = new HashMap<>();
        HashMap<Integer, Integer> countMap = new HashMap<>();
        int[] res = new int[queries.length];
        int uniqueColors = 0;

        for (int i = 0; i < queries.length; i++) 
        {
            int ball = queries[i][0];
            int col = queries[i][1];

            if (ballMap.containsKey(ball)) 
            {
                int oldCol = ballMap.get(ball);
                countMap.put(oldCol, countMap.get(oldCol) - 1);

                if (countMap.get(oldCol) == 0) 
                {
                    countMap.remove(oldCol);
                    uniqueColors--;
                }
            }

            ballMap.put(ball, col);
            countMap.put(col, countMap.getOrDefault(col, 0) + 1);

            if (countMap.get(col) == 1) 
            {
                uniqueColors++;
            }

            res[i] = uniqueColors;
        }

        return res;
    }
}
