class Solution 
{
    public int[] findRedundantConnection(int[][] edges) 
    {
        Map<Integer, List<Integer>> graph = new HashMap<>();

        for (int[] edge : edges) 
        {
            int u = edge[0], v = edge[1];

            if (hasCycle(u, v, graph)) 
            {
                return edge;
            }

            graph.putIfAbsent(u, new ArrayList<>());
            graph.putIfAbsent(v, new ArrayList<>());
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        return new int[0];
    }

    private boolean hasCycle(int start, int target, Map<Integer, List<Integer>> graph) 
    {
        if (!graph.containsKey(start)) 
        {
            return false;
        }

        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) 
        {
            int node = queue.poll();
            for (int neighbor : graph.get(node)) 
            {
                if (neighbor == target) 
                {
                    return true;
                }
                if (!visited.contains(neighbor)) 
                {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return false;
    }
}
