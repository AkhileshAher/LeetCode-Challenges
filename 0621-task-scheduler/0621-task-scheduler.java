class Solution {

    static class Task {
        int time;
        int count;

        public Task(int time, int count) {
            this.time = time;
            this.count = count;
        }
    }

    public int leastInterval(char[] tasks, int n) {

        int time = 0;
        int[] freq = new int[26];

        PriorityQueue<Task> pq = new PriorityQueue<>(new Comparator<Task>() {
            public int compare(Task t1, Task t2) {
                return -Integer.compare(t1.count, t2.count);
            }
        });

        for (char task : tasks) {
            freq[task - 'A']++;
        }

        for (int count : freq) {
            if (count > 0) {
                pq.add(new Task(0, count));
            }
        }

        Queue<Task> q = new LinkedList<>();

        while (!pq.isEmpty() || !q.isEmpty()) {
            if (!q.isEmpty() && time - q.peek().time > n) {
                pq.add(q.remove());
            }
            if (!pq.isEmpty()) {
                Task t = pq.remove();
                t.count--;
                t.time = time;
                if (t.count > 0) {
                    q.add(t);
                }
            }
            time++;
        }
        return time;
    }
}