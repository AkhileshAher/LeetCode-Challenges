class Solution 
{
    public String findDifferentBinaryString(String[] nums) 
    {
        Set<String> s = new HashSet<>();

        for (String num : nums) 
        {
            s.add(num);
        }

        int n = nums.length;
        for (int i = 0; i < (1 << n); i = i + 1) 
        {
            String b = Integer.toBinaryString(i);
            while (b.length() < n) 
            {
                b = "0" + b;
            }

            if (!s.contains(b)) 
            {
                return b;
            }
        }
        return "";
    }
}
