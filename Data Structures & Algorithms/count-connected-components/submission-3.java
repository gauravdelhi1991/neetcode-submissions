class Solution {
    public int countComponents(int n, int[][] edges) {
        boolean[] visited = new boolean[n];
        Map<Integer, Set<Integer>> adj = new HashMap<>();

        for (int[] edge : edges) {
            adj.computeIfAbsent(edge[0], k -> new HashSet<>()).add(edge[1]);
            adj.computeIfAbsent(edge[1], k -> new HashSet<>()).add(edge[0]);
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                dfs(i, adj, visited);
            }
        }

        return count;
    }

    private void dfs(int num, Map<Integer, Set<Integer>> adj, boolean[] visited) {
        for (int nei : adj.getOrDefault(num, new HashSet<>())) {
            if (!visited[nei]) {
                visited[nei] = true;
                dfs(nei, adj, visited);
            }
        }
    }
}
