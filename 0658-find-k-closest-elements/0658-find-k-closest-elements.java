class Solution {

    static class Info implements Comparable<Info> {
        int num;
        int x;

        public Info(int num, int x) {
            this.num = num;
            this.x = x;
        }

        @Override
        public int compareTo(Info b) {
            if(Math.abs(this.num - this.x) == Math.abs(b.num - b.x)) {
                return this.num - b.num;
            }
            return Math.abs(this.num - this.x) - Math.abs(b.num - b.x);
        }

    }

    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        
        PriorityQueue<Info> pq = new PriorityQueue<>();
        
        for(int num : arr) {
            pq.add(new Info(num,x));
        }

        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<k;i++) {
            ans.add(pq.remove().num);
        }
        Collections.sort(ans);
        return ans;
    }
}