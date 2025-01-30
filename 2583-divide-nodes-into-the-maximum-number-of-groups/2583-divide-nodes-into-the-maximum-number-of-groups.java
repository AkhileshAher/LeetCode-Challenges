import java.util.*;

class Solution {
    public int magnificentSets(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        int[] color = new int[n + 1];
        Arrays.fill(color, 0);
        int maxGroups = 0;

        for (int i = 1; i <= n; i++) {
            if (color[i] == 0) {
                List<Integer> component = new ArrayList<>();
                if (!isBipartite(i, graph, color, component)) return -1;
                maxGroups += findMaxDepth(component, graph);
            }
        }
        return maxGroups;
    }

    private boolean isBipartite(int node, List<List<Integer>> graph, int[] color, List<Integer> component) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(node);
        color[node] = 1;
        component.add(node);

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int neighbor : graph.get(curr)) {
                if (color[neighbor] == 0) {
                    color[neighbor] = -color[curr];
                    queue.offer(neighbor);
                    component.add(neighbor);
                } else if (color[neighbor] == color[curr]) return false;
            }
        }
        return true;
    }

    private int findMaxDepth(List<Integer> component, List<List<Integer>> graph) {
        int maxDepth = 0;
        for (int node : component) {
            maxDepth = Math.max(maxDepth, bfsMaxDepth(node, graph));
        }
        return maxDepth;
    }

    private int bfsMaxDepth(int start, List<List<Integer>> graph) {
        Queue<Integer> queue = new LinkedList<>();
        Map<Integer, Integer> depth = new HashMap<>();
        queue.offer(start);
        depth.put(start, 1);
        int maxDepth = 1;

        while (!queue.isEmpty()) {
            int node = queue.poll();
            int d = depth.get(node);
            for (int neighbor : graph.get(node)) {
                if (!depth.containsKey(neighbor)) {
                    depth.put(neighbor, d + 1);
                    maxDepth = Math.max(maxDepth, d + 1);
                    queue.offer(neighbor);
                }
            }
        }
        return maxDepth;
    }
}
