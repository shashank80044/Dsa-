
class Solution {
    List<Integer>[] adj;
    boolean[] visited;
    int vertices;
    int degreeSum;

    public int countCompleteComponents(int n, int[][] edges) {
        adj = new ArrayList[n];
        visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        // Build adjacency list
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj[u].add(v);
            adj[v].add(u);
        }

        int ans = 0;

        // Traverse every connected component
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                vertices = 0;
                degreeSum = 0;

                dfs(i);

                int edgeCount = degreeSum / 2;

                if (edgeCount == vertices * (vertices - 1) / 2) {
                    ans++;
                }
            }
        }

        return ans;
    }

    private void dfs(int node) {
        visited[node] = true;

        vertices++;
        degreeSum += adj[node].size();

        for (int neighbor : adj[node]) {
            if (!visited[neighbor]) {
                dfs(neighbor);
            }
        }
    }
}
