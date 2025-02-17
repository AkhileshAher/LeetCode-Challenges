class Solution 
{
    public int numTilePossibilities(String tiles) 
    {
        Map<Character, Integer> countMap = new HashMap<>();
        for (char ch : tiles.toCharArray()) 
        {
            countMap.put(ch, countMap.getOrDefault(ch, 0) + 1);
        }
        return backtrack(countMap);
    }

    private int backtrack(Map<Character, Integer> countMap) 
    {
        int sum = 0;

        for (char ch : countMap.keySet()) 
        {
            if (countMap.get(ch) > 0) 
            {
                sum = sum + 1;
                countMap.put(ch, countMap.get(ch) - 1);
                sum = sum + backtrack(countMap);
                countMap.put(ch, countMap.get(ch) + 1);
            }
        }
        return sum;
    }
}
