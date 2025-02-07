import java.util.HashMap;

class Solution 
{
    public int tupleSameProduct(int[] nums) 
    {
        HashMap<Integer, Integer> map = new HashMap<>();
        int res = 0;

        for (int i = 0; i < nums.length; i++) 
        {
            for (int j = i + 1; j < nums.length; j++) 
            {
                int prod = nums[i] * nums[j];

                if (map.containsKey(prod)) 
                {
                    res = res + 8 * map.get(prod);
                }

                int val = 1;
                if (map.containsKey(prod)) 
                {
                    val = map.get(prod) + 1;
                }

                map.put(prod, val);
            }
        }

        return res;
    }
}
