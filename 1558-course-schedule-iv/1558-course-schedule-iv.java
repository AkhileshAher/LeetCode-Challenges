import java.util.*;

class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new ArrayList<>());
        }
        for (int[] pre : prerequisites) {
            graph.get(pre[0]).add(pre[1]);
        }

        boolean[][] reachable = new boolean[numCourses][numCourses];
        for (int i = 0; i < numCourses; i++) {
            dfs(i, i, graph, reachable);
        }

        List<Boolean> result = new ArrayList<>();
        for (int[] query : queries) {
            result.add(reachable[query[0]][query[1]]);
        }
        return result;
    }

    private void dfs(int start, int current, Map<Integer, List<Integer>> graph, boolean[][] reachable) {
        for (int next : graph.get(current)) {
            if (!reachable[start][next]) {
                reachable[start][next] = true;
                dfs(start, next, graph, reachable);
            }
        }
    }
}
