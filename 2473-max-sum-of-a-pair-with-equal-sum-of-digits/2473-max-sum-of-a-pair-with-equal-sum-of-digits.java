class Solution 
{
    public int maximumSum(int[] nums) 
    {
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxSum = -1;

        for (int num : nums) 
        {
            int digitSum = getDigitSum(num);

            if (map.containsKey(digitSum)) 
            {
                int oldValue = map.get(digitSum);
                int newSum = oldValue + num;

                if (newSum > maxSum) 
                {
                    maxSum = newSum;
                }
                
                if (num > oldValue) 
                {
                    map.put(digitSum, num);
                }
            } 
            else 
            {
                map.put(digitSum, num);
            }
        }
        return maxSum;
    }

    private int getDigitSum(int num) 
    {
        int sum = 0;
        while (num > 0) 
        {
            sum = sum + (num % 10);
            num = num / 10;
        }
        return sum;
    }
}
