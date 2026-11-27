class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int low = 0;
        int high = 0;
        Map<Integer,Integer> map = new HashMap<>();
        int res = Integer.MIN_VALUE;
        int k = 2;

        while(high < n) {
            map.put(fruits[high],map.getOrDefault(fruits[high],0)+1);
            while(map.size() > k) {
                map.put(fruits[low],map.get(fruits[low])-1);
                if(map.get(fruits[low]) == 0) {
                    map.remove(fruits[low]);
                }
                low++;
            }
            if(map.size() <= k) {
                int len = high - low + 1;
                res = Math.max(res,len);
            }
            high++;
        }
        return res;
    }
}