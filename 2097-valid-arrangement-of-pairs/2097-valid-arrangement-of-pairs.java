import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outDegree.merge(u, 1, Integer::sum);
            inDegree.merge(v, 1, Integer::sum);
        }

        int startNode = pairs[0][0];
        for (int node : outDegree.keySet()) {
            if (outDegree.getOrDefault(node, 0) - inDegree.getOrDefault(node, 0) == 1) {
                startNode = node;
                break;
            }
        }

        List<int[]> path = new ArrayList<>();
        dfs(startNode, graph, path);
        Collections.reverse(path);

        return path.toArray(new int[pairs.length][2]);
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> graph, List<int[]> path) {
        Deque<Integer> neighbors = graph.get(u);
        while (neighbors != null && !neighbors.isEmpty()) {
            int v = neighbors.pollFirst();
            dfs(v, graph, path);
            path.add(new int[]{u, v});
        }
    }
}
