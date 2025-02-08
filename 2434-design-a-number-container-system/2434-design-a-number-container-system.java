class NumberContainers
{
    private Map<Integer, Integer> map;
    private Map<Integer, TreeSet<Integer>> numMap;

    public NumberContainers()
    {
        map = new HashMap<Integer, Integer>();
        numMap = new HashMap<Integer, TreeSet<Integer>>();
    }

    public void change(int index, int number)
    {
        if (map.containsKey(index))
        {
            int oldNum = map.get(index);
            if (numMap.containsKey(oldNum))
            {
                numMap.get(oldNum).remove(index);
                if (numMap.get(oldNum).isEmpty())
                {
                    numMap.remove(oldNum);
                }
            }
        }

        map.put(index, number);

        if (!numMap.containsKey(number))
        {
            numMap.put(number, new TreeSet<Integer>());
        }

        numMap.get(number).add(index);
    }

    public int find(int number)
    {
        if (!numMap.containsKey(number) || numMap.get(number).isEmpty())
        {
            return -1;
        }

        return numMap.get(number).first();
    }
}
