class Solution {
    public int maximumInvitations(int[] favorite) {
    int n = favorite.length;
    int[] inDegree = new int[n];
    
    for (int f : favorite) {
        inDegree[f]++;
    }
    
    boolean[] visited = new boolean[n];
    int[] pathLen = new int[n];
    
    Queue<Integer> queue = new ArrayDeque<>();
    
    for (int i = 0; i < n; i++) {
        if (inDegree[i] == 0) {
            queue.offer(i);
        }
    }
    
    while (!queue.isEmpty()) {
        int curr = queue.poll();
        visited[curr] = true;
        int next = favorite[curr];
        
        pathLen[next] = Math.max(pathLen[next], pathLen[curr] + 1);
        
        if (--inDegree[next] == 0) {
            queue.offer(next);
        }
    }
    
    int maxCycle = 0;
    int totalTwoCyclePath = 0;
    
    for (int i = 0; i < n; i++) {
        if (visited[i]) continue;
        
        int cycleLength = 0;
        int curr = i;
        
        while (!visited[curr]) {
            visited[curr] = true;
            curr = favorite[curr];
            cycleLength++;
        }
        
        if (cycleLength == 2) {
            totalTwoCyclePath += pathLen[i] + pathLen[favorite[i]] + 2;
        } else {
            maxCycle = Math.max(maxCycle, cycleLength);
        }
    }
    
    return Math.max(maxCycle, totalTwoCyclePath);
}

}