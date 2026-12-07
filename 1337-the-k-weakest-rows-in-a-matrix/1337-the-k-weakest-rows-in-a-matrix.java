class Solution {

    static class Info implements Comparable<Info> {
        int rownum;
        int soldiers;
        int civilians;

        public Info(int rownum, int soldiers, int civilians) {
            this.rownum = rownum;
            this.soldiers = soldiers;
            this.civilians = civilians;
        }

        @Override
        public int compareTo(Info info) {
            if(info.soldiers != this.soldiers) {
                return this.soldiers - info.soldiers;
            }
            return this.rownum - info.rownum;
        }
    }

    public int[] kWeakestRows(int[][] mat, int k) {

        PriorityQueue<Info> pq = new PriorityQueue<>();

        for(int i=0;i<mat.length;i++) {
            int civilcnt = 0;
            int solcnt = 0;
            for(int j=0;j<mat[0].length;j++) {
                if(mat[i][j] == 0) {
                    civilcnt++;
                } else {
                    solcnt++;
                }
            }
            pq.add(new Info(i,solcnt,civilcnt));
        }

        int[] ans = new int[k];
        for(int i=0;i<k;i++) {
            ans[i] = pq.remove().rownum;
        }
        return ans;
    }
}