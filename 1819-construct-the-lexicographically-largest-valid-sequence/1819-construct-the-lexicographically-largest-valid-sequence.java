import java.util.Arrays;

class Solution 
{
    public int[] constructDistancedSequence(int n) 
    {
        int size = 2 * n - 1;
        int[] res = new int[size];
        boolean[] used = new boolean[n + 1];
        Arrays.fill(res, 0);
        backtrack(res, used, n, 0);
        return res;
    }

    private boolean backtrack(int[] res, boolean[] used, int n, int index) 
    {
        while (index < res.length && res[index] != 0) 
        {
            index = index + 1;
        }

        if (index == res.length) 
        {
            return true;
        }

        for (int num = n; num >= 1; num--) 
        {
            if (used[num]) 
            {
                continue;
            }

            if (num == 1 || (index + num < res.length && res[index + num] == 0)) 
            {
                res[index] = num;
                if (num != 1) 
                {
                    res[index + num] = num;
                }
                used[num] = true;

                if (backtrack(res, used, n, index + 1)) 
                {
                    return true;
                }

                res[index] = 0;
                if (num != 1) 
                {
                    res[index + num] = 0;
                }
                used[num] = false;
            }
        }
        return false;
    }
}
