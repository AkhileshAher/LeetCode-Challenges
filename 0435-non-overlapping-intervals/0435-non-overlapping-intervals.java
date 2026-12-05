class Solution {

    static class Interval {
        int id;
        int startTime;
        int endTime;

        public Interval(int id, int startTime, int endTime) {
            this.id= id;
            this.startTime = startTime;
            this.endTime = endTime;
        }
    }

    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;

        List<Interval> list = new ArrayList<>();

        for(int i=0;i<n;i++) {
            list.add(new Interval(i,intervals[i][0],intervals[i][1]));
        }

        Collections.sort(list,(a,b) -> a.endTime - b.endTime);

        int cnt = 1;
        int freeTime = list.get(0).endTime;

        for(int i=1;i<list.size();i++) {
            Interval interval = list.get(i);
            if(freeTime <= interval.startTime) {
                cnt++;
                freeTime = interval.endTime;
            }
        }
        return n-cnt;
    }
}